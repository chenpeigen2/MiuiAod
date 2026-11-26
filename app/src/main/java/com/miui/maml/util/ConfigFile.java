package com.miui.maml.util;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.aod.common.StyleInfo;
import com.miui.maml.folme.AnimatedProperty;
import com.miui.maml.util.Utils;
import com.xiaomi.onetrack.api.am;
import com.xiaomi.onetrack.api.bf;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import javax.xml.parsers.DocumentBuilderFactory;
import miui.content.res.ThemeNativeUtils;
import miui.content.res.ThemeResources;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes2.dex */
public class ConfigFile {
    public static final String DATA = "data";
    private static final String LOG_TAG = "ConfigFile";
    private static final String METHOD = "saveConfigFile";
    public static final String PATH = "path";
    public static final String TAG_APP_PICKER = "AppPicker";
    public static final String TAG_CHECK_BOX = "CheckBox";
    private static final String TAG_GADGET = "Gadget";
    private static final String TAG_GADGETS = "Gadgets";
    public static final String TAG_GROUP = "Group";
    public static final String TAG_IMAGE_PICKER = "ImagePicker";
    public static final String TAG_NUMBER_CHOICE = "NumberChoice";
    public static final String TAG_NUMBER_INPUT = "NumberInput";
    private static final String TAG_ROOT = "Config";
    public static final String TAG_STRING_CHOICE = "StringChoice";
    public static final String TAG_STRING_INPUT = "StringInput";
    private static final String TAG_TASK = "Intent";
    private static final String TAG_TASKS = "Tasks";
    private static final String TAG_VARIABLE = "Variable";
    private static final String TAG_VARIABLES = "Variables";
    private static final String URI = "content://com.miui.maml.provider";
    private boolean mDirty;
    private String mFilePath;
    private boolean mSaveViaProvider;
    private HashMap<String, Variable> mVariables = new HashMap<>();
    private HashMap<String, Task> mTasks = new HashMap<>();
    private ArrayList<Gadget> mGadgets = new ArrayList<>();

    public interface OnLoadElementListener {
        void OnLoadElement(Element element);
    }

    public static class Variable {
        public String name;
        public String type;
        public String value;
    }

    public static class Gadget {
        public String path;
        public int x;
        public int y;

        public Gadget(String str, int i, int i2) {
            this.path = str;
            this.x = i;
            this.y = i2;
        }
    }

    public Collection<Variable> getVariables() {
        return this.mVariables.values();
    }

    public Collection<Task> getTasks() {
        return this.mTasks.values();
    }

    public Collection<Gadget> getGadgets() {
        return this.mGadgets;
    }

    public boolean save(Context context) {
        boolean z = this.mDirty;
        this.mDirty = false;
        return !z || save(this.mFilePath, context);
    }

    public boolean save(String str, Context context) {
        StringBuilder sb = new StringBuilder();
        writeTag(sb, TAG_ROOT, false);
        writeVariables(sb);
        writeTasks(sb);
        writeGadgets(sb);
        writeTag(sb, TAG_ROOT, true);
        if (this.mSaveViaProvider) {
            new SaveAsyncTask(context, sb.toString(), str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return true;
        }
        Utils.removeFile(str);
        String str2 = null;
        try {
            createNewFile(str);
        } catch (IOException e) {
            try {
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    str2 = externalFilesDir.getPath() + File.separator + "temp";
                }
                createNewFile(str2);
            } catch (Exception unused) {
                MamlLog.e(LOG_TAG, "create target file failed" + e);
                return false;
            }
        } catch (Exception e2) {
            MamlLog.e(LOG_TAG, "create target file or temp file failed" + e2);
            return false;
        }
        try {
            if (new File(str).exists()) {
                Utils.writeDataToFile(str, sb.toString());
            } else {
                if (TextUtils.isEmpty(str2) || !new File(str2).exists()) {
                    MamlLog.w(LOG_TAG, "target file and temp file are not exists");
                    return false;
                }
                Utils.writeDataToFile(str2, sb.toString());
                Utils.copyFile(str2, str);
                Utils.removeFile(str2);
            }
            ThemeNativeUtils.updateFilePermissionWithThemeContext(str);
            return true;
        } catch (Exception e3) {
            MamlLog.e(LOG_TAG, "write file error" + e3);
            return false;
        }
    }

    public void setSaveViaProvider(boolean z) {
        this.mSaveViaProvider = z;
    }

    public boolean load(String str) {
        return load(str, false);
    }

    public boolean loadByIconStream(String str) {
        return load(str, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0027, code lost:
    
        if (r4 != null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean load(String str, boolean z) {
        InputStream fileInputStream;
        this.mFilePath = str;
        this.mVariables.clear();
        this.mTasks.clear();
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        try {
            if (z) {
                fileInputStream = ThemeResources.getSystem().getIconStream(str, (long[]) null);
            } else {
                fileInputStream = new FileInputStream(str);
            }
            if (fileInputStream != null) {
                try {
                    Element documentElement = newInstance.newDocumentBuilder().parse(fileInputStream).getDocumentElement();
                    if (documentElement == null) {
                        if (fileInputStream == null) {
                            return false;
                        }
                    } else {
                        if (documentElement.getNodeName().equals(TAG_ROOT)) {
                            loadVariables(documentElement);
                            loadTasks(documentElement);
                            loadGadgets(documentElement);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return true;
                        }
                        if (fileInputStream == null) {
                            return false;
                        }
                    }
                } finally {
                }
            }
            fileInputStream.close();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getVariable(String str) {
        Variable variable = this.mVariables.get(str);
        if (variable == null) {
            return null;
        }
        return variable.value;
    }

    public void putString(String str, String str2) {
        put(str, str2, "string");
        this.mDirty = true;
    }

    public void putNumber(String str, String str2) {
        put(str, str2, "number");
        this.mDirty = true;
    }

    public void putNumber(String str, double d) {
        putNumber(str, Utils.doubleToString(d));
    }

    public void putTask(Task task) {
        if (task == null || TextUtils.isEmpty(task.id)) {
            return;
        }
        this.mTasks.put(task.id, task);
        this.mDirty = true;
    }

    public void putGadget(Gadget gadget) {
        if (gadget == null) {
            return;
        }
        this.mGadgets.add(gadget);
        this.mDirty = true;
    }

    public void removeGadget(Gadget gadget) {
        this.mGadgets.remove(gadget);
        this.mDirty = true;
    }

    public void moveGadget(Gadget gadget, int i) {
        if (this.mGadgets.remove(gadget)) {
            this.mGadgets.add(i, gadget);
        }
    }

    public Task getTask(String str) {
        return this.mTasks.get(str);
    }

    public void loadDefaultSettings(Element element) {
        if (element == null || !element.getNodeName().equals(TAG_ROOT)) {
            return;
        }
        Utils.traverseXmlElementChildren(element, "Group", new Utils.XmlTraverseListener() { // from class: com.miui.maml.util.ConfigFile.1
            @Override // com.miui.maml.util.Utils.XmlTraverseListener
            public void onChild(Element element2) {
                Utils.traverseXmlElementChildren(element2, null, new Utils.XmlTraverseListener() { // from class: com.miui.maml.util.ConfigFile.1.1
                    @Override // com.miui.maml.util.Utils.XmlTraverseListener
                    public void onChild(Element element3) {
                        String nodeName = element3.getNodeName();
                        String attribute = element3.getAttribute("id");
                        if (ConfigFile.TAG_STRING_INPUT.equals(nodeName)) {
                            ConfigFile.this.putString(attribute, element3.getAttribute(StyleInfo.DEFAULT_PARAMETER));
                            return;
                        }
                        if (ConfigFile.TAG_CHECK_BOX.equals(nodeName)) {
                            ConfigFile.this.putNumber(attribute, element3.getAttribute(StyleInfo.DEFAULT_PARAMETER).equals("1") ? "1" : "0");
                            return;
                        }
                        if (ConfigFile.TAG_NUMBER_INPUT.equals(nodeName)) {
                            ConfigFile.this.putNumber(attribute, Utils.doubleToString(Utils.getAttrAsFloat(element3, StyleInfo.DEFAULT_PARAMETER, TextStyleCategoryInfo.MAX_TEXTSIZE)));
                            return;
                        }
                        if (ConfigFile.TAG_STRING_CHOICE.equals(nodeName)) {
                            ConfigFile.this.putString(attribute, element3.getAttribute(StyleInfo.DEFAULT_PARAMETER));
                        } else if (ConfigFile.TAG_NUMBER_CHOICE.equals(nodeName)) {
                            ConfigFile.this.putNumber(attribute, Utils.doubleToString(Utils.getAttrAsFloat(element3, StyleInfo.DEFAULT_PARAMETER, TextStyleCategoryInfo.MAX_TEXTSIZE)));
                        } else if (ConfigFile.TAG_APP_PICKER.equals(nodeName)) {
                            ConfigFile.this.putTask(Task.load(element3));
                        }
                    }
                });
            }
        });
    }

    private void createNewFile(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        file.getParentFile().mkdirs();
        file.delete();
        file.createNewFile();
    }

    private void writeVariables(StringBuilder sb) {
        if (this.mVariables.size() == 0) {
            return;
        }
        writeTag(sb, TAG_VARIABLES, false);
        String[] strArr = {bf.a, "type", am.t};
        for (Variable variable : this.mVariables.values()) {
            writeTag(sb, "Variable", strArr, new String[]{variable.name, variable.type, variable.value});
        }
        writeTag(sb, TAG_VARIABLES, true);
    }

    private void writeTasks(StringBuilder sb) {
        if (this.mTasks.size() == 0) {
            return;
        }
        writeTag(sb, TAG_TASKS, false);
        String[] strArr = {Task.TAG_ID, Task.TAG_ACTION, Task.TAG_TYPE, Task.TAG_CATEGORY, Task.TAG_PACKAGE, Task.TAG_CLASS, Task.TAG_NAME};
        for (Task task : this.mTasks.values()) {
            writeTag(sb, TAG_TASK, strArr, new String[]{task.id, task.action, task.type, task.category, task.packageName, task.className, task.name}, true);
        }
        writeTag(sb, TAG_TASKS, true);
    }

    private void writeGadgets(StringBuilder sb) {
        if (this.mGadgets.size() == 0) {
            return;
        }
        writeTag(sb, TAG_GADGETS, false);
        String[] strArr = {"path", AnimatedProperty.PROPERTY_NAME_X, AnimatedProperty.PROPERTY_NAME_Y};
        Iterator<Gadget> it = this.mGadgets.iterator();
        while (it.hasNext()) {
            Gadget next = it.next();
            writeTag(sb, TAG_GADGET, strArr, new String[]{next.path, String.valueOf(next.x), String.valueOf(next.y)}, true);
        }
        writeTag(sb, TAG_GADGETS, true);
    }

    private static void writeTag(StringBuilder sb, String str, boolean z) {
        sb.append("<");
        if (z) {
            sb.append("/");
        }
        sb.append(str);
        sb.append(">\n");
    }

    private static void writeTag(StringBuilder sb, String str, String[] strArr, String[] strArr2) {
        writeTag(sb, str, strArr, strArr2, true);
    }

    private static void writeTag(StringBuilder sb, String str, String[] strArr, String[] strArr2, boolean z) {
        sb.append("<");
        sb.append(str);
        for (int i = 0; i < strArr.length; i++) {
            if (!z || !TextUtils.isEmpty(strArr2[i])) {
                sb.append(" ");
                sb.append(strArr[i]);
                sb.append("=\"");
                sb.append(strArr2[i]);
                sb.append("\"");
            }
        }
        sb.append("/>\n");
    }

    private void loadVariables(Element element) {
        loadList(element, TAG_VARIABLES, "Variable", new OnLoadElementListener() { // from class: com.miui.maml.util.ConfigFile.2
            @Override // com.miui.maml.util.ConfigFile.OnLoadElementListener
            public void OnLoadElement(Element element2) {
                ConfigFile.this.put(element2.getAttribute(bf.a), element2.getAttribute(am.t), element2.getAttribute("type"));
            }
        });
    }

    private void loadTasks(Element element) {
        loadList(element, TAG_TASKS, TAG_TASK, new OnLoadElementListener() { // from class: com.miui.maml.util.ConfigFile.3
            @Override // com.miui.maml.util.ConfigFile.OnLoadElementListener
            public void OnLoadElement(Element element2) {
                ConfigFile.this.putTask(Task.load(element2));
            }
        });
    }

    private void loadGadgets(Element element) {
        loadList(element, TAG_GADGETS, TAG_GADGET, new OnLoadElementListener() { // from class: com.miui.maml.util.ConfigFile.4
            @Override // com.miui.maml.util.ConfigFile.OnLoadElementListener
            public void OnLoadElement(Element element2) {
                if (element2 != null) {
                    ConfigFile.this.putGadget(new Gadget(element2.getAttribute("path"), Utils.getAttrAsInt(element2, AnimatedProperty.PROPERTY_NAME_X, 0), Utils.getAttrAsInt(element2, AnimatedProperty.PROPERTY_NAME_Y, 0)));
                }
            }
        });
    }

    private void loadList(Element element, String str, String str2, OnLoadElementListener onLoadElementListener) {
        Element child = Utils.getChild(element, str);
        if (child == null) {
            return;
        }
        NodeList childNodes = child.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node item = childNodes.item(i);
            if (item.getNodeType() == 1 && item.getNodeName().equals(str2)) {
                onLoadElementListener.OnLoadElement((Element) item);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void put(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        if ("string".equals(str3) || "number".equals(str3)) {
            Variable variable = this.mVariables.get(str);
            if (variable == null) {
                variable = new Variable();
                variable.name = str;
                this.mVariables.put(str, variable);
            }
            variable.type = str3;
            variable.value = str2;
        }
    }

    public class SaveAsyncTask extends AsyncTask<Void, Void, Void> {
        private Context mContext;
        private String mData;
        private String mPath;

        public SaveAsyncTask(Context context, String str, String str2) {
            this.mContext = context;
            this.mData = str;
            this.mPath = str2;
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            try {
                Uri parse = Uri.parse(ConfigFile.URI);
                Bundle bundle = new Bundle();
                bundle.putString("data", this.mData);
                bundle.putString("path", this.mPath);
                this.mContext.getContentResolver().call(parse, ConfigFile.METHOD, (String) null, bundle);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }
}
