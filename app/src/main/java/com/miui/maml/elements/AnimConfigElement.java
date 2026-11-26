package com.miui.maml.elements;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.ArraySet;
import com.miui.aod.components.view.BaseStyleSelectView;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import com.miui.maml.data.IndexedVariable;
import com.miui.maml.data.Variables;
import com.miui.maml.folme.ConfigValue;
import com.xiaomi.onetrack.api.bf;
import java.util.concurrent.ConcurrentHashMap;
import miuix.animation.utils.EaseManager;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;

/* loaded from: classes2.dex */
public class AnimConfigElement extends ConfigElement {
    public static final String TAG_NAME = "AnimConfig";
    private ConcurrentHashMap<String, ConfigData> mConfigs;

    public class ConfigData {
        public IndexedVariable mDelay;
        public IndexedVariable mEase;
        public IndexedVariable mEaseLen;
        public IndexedVariable mFromSpeed;
        public IndexedVariable mOnBeginCallback;
        public IndexedVariable mOnBeginCallbackLen;
        public IndexedVariable mOnCompleteCallback;
        public IndexedVariable mOnCompleteCallbackLen;
        public IndexedVariable mOnUpdateCallback;
        public IndexedVariable mOnUpdateCallbackLen;
        public IndexedVariable mProperty;
        public IndexedVariable mPropertyLen;

        private ConfigData() {
        }
    }

    public AnimConfigElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        ConcurrentHashMap<String, ConfigData> concurrentHashMap = new ConcurrentHashMap<>();
        this.mConfigs = concurrentHashMap;
        if (this.mHasName) {
            String str = this.mName;
            concurrentHashMap.put(str, getConfigData(element, str));
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            for (int i = 0; i < length; i++) {
                if (childNodes.item(i).getNodeType() == 1) {
                    Element element2 = (Element) childNodes.item(i);
                    if ("Special".equals(element2.getTagName())) {
                        String attribute = element2.getAttribute(bf.a);
                        if (!TextUtils.isEmpty(attribute)) {
                            String str2 = this.mName + "." + attribute;
                            this.mConfigs.put(str2, getConfigData(element2, str2));
                        }
                    }
                }
            }
        }
    }

    public void updateConfigData(String str, String str2, Expression[] expressionArr) {
        ConfigData configData = this.mConfigs.get(str);
        if (configData == null) {
            configData = new ConfigData();
            this.mConfigs.put(str, configData);
        }
        updateConfigIndexVariable(configData, str, str2, expressionArr);
    }

    public void removeConfigData(String str, String str2) {
        ConfigData configData = this.mConfigs.get(str);
        if (configData != null) {
            removeConfigIndexVariable(configData, str2);
        }
    }

    public void clearConfigData() {
        for (ConfigData configData : this.mConfigs.values()) {
            removeConfigIndexVariable(configData, "fromSpeed");
            removeConfigIndexVariable(configData, "delay");
            removeConfigIndexVariable(configData, "ease");
            removeConfigIndexVariable(configData, "property");
            removeConfigIndexVariable(configData, "onUpdate");
            removeConfigIndexVariable(configData, "onBegin");
            removeConfigIndexVariable(configData, "onComplete");
        }
        this.mConfigs.clear();
    }

    @Override // com.miui.maml.elements.ConfigElement
    public void evaluateConfigValue() {
        this.mTempValueList.clear();
        for (ConfigData configData : this.mConfigs.values()) {
            ConfigValue configValue = new ConfigValue();
            IndexedVariable indexedVariable = configData.mDelay;
            if (indexedVariable != null) {
                configValue.mDelay = (long) indexedVariable.getDouble();
            }
            if (configData.mFromSpeed != null) {
                configValue.mFromSpeed = (long) configData.mFromSpeed.getDouble();
                configValue.mHasFromSpeed = true;
            }
            IndexedVariable indexedVariable2 = configData.mEase;
            if (indexedVariable2 != null) {
                configValue.mEase = getEase(indexedVariable2);
            }
            IndexedVariable indexedVariable3 = configData.mProperty;
            if (indexedVariable3 != null) {
                getConfigValueFromVarToSet(indexedVariable3, configValue.mRelatedProperty);
            }
            IndexedVariable indexedVariable4 = configData.mOnBeginCallback;
            if (indexedVariable4 != null) {
                getConfigValueFromVarToSet(indexedVariable4, configValue.mOnBeginCallback);
            }
            IndexedVariable indexedVariable5 = configData.mOnCompleteCallback;
            if (indexedVariable5 != null) {
                getConfigValueFromVarToSet(indexedVariable5, configValue.mOnCompleteCallback);
            }
            IndexedVariable indexedVariable6 = configData.mOnUpdateCallback;
            if (indexedVariable6 != null) {
                getConfigValueFromVarToSet(indexedVariable6, configValue.mOnUpdateCallback);
            }
            this.mTempValueList.add(configValue);
        }
    }

    private EaseManager.EaseStyle getEase(IndexedVariable indexedVariable) {
        Object obj = indexedVariable != null ? indexedVariable.get() : null;
        if (obj != null && (obj instanceof double[])) {
            double[] dArr = (double[]) obj;
            if (dArr.length > 0) {
                int i = (int) dArr[0];
                float[] fArr = new float[dArr.length - 1];
                int length = dArr.length;
                for (int i2 = 1; i2 < length; i2++) {
                    fArr[i2 - 1] = (float) dArr[i2];
                }
                try {
                    return EaseManager.getStyle(i, fArr);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    private void getConfigValueFromVarToSet(IndexedVariable indexedVariable, ArraySet arraySet) {
        Object obj = indexedVariable != null ? indexedVariable.get() : null;
        if (obj == null || !(obj instanceof String[])) {
            return;
        }
        for (String str : (String[]) obj) {
            arraySet.add(str);
        }
    }

    private ConfigData getConfigData(Element element, String str) {
        Variables variables = getVariables();
        ConfigData configData = new ConfigData();
        NamedNodeMap attributes = element.getAttributes();
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            String nodeName = attributes.item(i).getNodeName();
            Expression[] buildMultiple = Expression.buildMultiple(variables, element.getAttribute(nodeName));
            if (buildMultiple != null) {
                updateConfigIndexVariable(configData, str, nodeName, buildMultiple);
            }
        }
        return configData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0176  */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v5, types: [double[]] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Double] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateConfigIndexVariable(ConfigData configData, String str, String str2, @NonNull Expression[] expressionArr) {
        String str3;
        Variables variables;
        int i;
        IndexedVariable indexedVariable;
        boolean z;
        boolean z2;
        IndexedVariable indexedVariable2;
        IndexedVariable indexedVariable3;
        int length;
        Object obj;
        IndexedVariable indexedVariable4;
        str3 = str + "." + str2;
        variables = getVariables();
        str2.getClass();
        i = 0;
        indexedVariable = null;
        switch (str2) {
            case "onComplete":
                if (configData.mOnCompleteCallback == null) {
                    configData.mOnCompleteCallback = new IndexedVariable(str3, variables, false);
                }
                if (configData.mOnCompleteCallbackLen == null) {
                    configData.mOnCompleteCallbackLen = new IndexedVariable(str3 + VariableElement.LENGTH_SUFFIX, variables, true);
                }
                IndexedVariable indexedVariable5 = configData.mOnCompleteCallback;
                indexedVariable = configData.mOnCompleteCallbackLen;
                indexedVariable4 = indexedVariable5;
                z2 = false;
                z = false;
                indexedVariable3 = indexedVariable4;
                length = expressionArr.length;
                if (length > 0) {
                    if (z2) {
                        obj = Double.valueOf(expressionArr[0].evaluate());
                    } else if (z) {
                        obj = new double[length];
                        while (i < length) {
                            Expression expression = expressionArr[i];
                            if (expression != null) {
                                ((double[]) obj)[i] = expression.evaluate();
                            }
                            i++;
                        }
                    } else {
                        obj = new String[length];
                        while (i < length) {
                            Expression expression2 = expressionArr[i];
                            if (expression2 != null) {
                                ((String[]) obj)[i] = expression2.evaluateStr();
                            }
                            i++;
                        }
                    }
                    indexedVariable3.set(obj);
                    if (indexedVariable != null) {
                        indexedVariable.set(length);
                        break;
                    }
                }
                break;
            case "onBegin":
                if (configData.mOnBeginCallback == null) {
                    configData.mOnBeginCallback = new IndexedVariable(str3, variables, false);
                }
                if (configData.mOnBeginCallbackLen == null) {
                    configData.mOnBeginCallbackLen = new IndexedVariable(str3 + VariableElement.LENGTH_SUFFIX, variables, true);
                }
                IndexedVariable indexedVariable6 = configData.mOnBeginCallback;
                indexedVariable = configData.mOnBeginCallbackLen;
                indexedVariable4 = indexedVariable6;
                z2 = false;
                z = false;
                indexedVariable3 = indexedVariable4;
                length = expressionArr.length;
                if (length > 0) {
                }
                break;
            case "property":
                if (configData.mProperty == null) {
                    configData.mProperty = new IndexedVariable(str3, variables, false);
                }
                if (configData.mPropertyLen == null) {
                    configData.mPropertyLen = new IndexedVariable(str3 + VariableElement.LENGTH_SUFFIX, variables, true);
                }
                IndexedVariable indexedVariable7 = configData.mProperty;
                indexedVariable = configData.mPropertyLen;
                indexedVariable4 = indexedVariable7;
                z2 = false;
                z = false;
                indexedVariable3 = indexedVariable4;
                length = expressionArr.length;
                if (length > 0) {
                }
                break;
            case "ease":
                if (configData.mEase == null) {
                    configData.mEase = new IndexedVariable(str3, variables, false);
                }
                if (configData.mEaseLen == null) {
                    configData.mEaseLen = new IndexedVariable(str3 + VariableElement.LENGTH_SUFFIX, variables, true);
                }
                IndexedVariable indexedVariable8 = configData.mEase;
                indexedVariable = configData.mEaseLen;
                z = true;
                z2 = false;
                indexedVariable3 = indexedVariable8;
                length = expressionArr.length;
                if (length > 0) {
                }
                break;
            case "fromSpeed":
                if (configData.mFromSpeed == null) {
                    configData.mFromSpeed = new IndexedVariable(str3, variables, true);
                }
                indexedVariable2 = configData.mFromSpeed;
                z2 = true;
                z = false;
                indexedVariable3 = indexedVariable2;
                length = expressionArr.length;
                if (length > 0) {
                }
                break;
            case "delay":
                if (configData.mDelay == null) {
                    configData.mDelay = new IndexedVariable(str3, variables, true);
                }
                indexedVariable2 = configData.mDelay;
                z2 = true;
                z = false;
                indexedVariable3 = indexedVariable2;
                length = expressionArr.length;
                if (length > 0) {
                }
                break;
            case "onUpdate":
                if (configData.mOnUpdateCallback == null) {
                    configData.mOnUpdateCallback = new IndexedVariable(str3, variables, false);
                }
                if (configData.mOnUpdateCallbackLen == null) {
                    configData.mOnUpdateCallbackLen = new IndexedVariable(str3 + VariableElement.LENGTH_SUFFIX, variables, true);
                }
                IndexedVariable indexedVariable9 = configData.mOnUpdateCallback;
                indexedVariable = configData.mOnUpdateCallbackLen;
                indexedVariable4 = indexedVariable9;
                z2 = false;
                z = false;
                indexedVariable3 = indexedVariable4;
                length = expressionArr.length;
                if (length > 0) {
                }
                break;
        }
    }

    private void removeConfigIndexVariable(ConfigData configData, String str) {
        str.getClass();
        switch (str) {
            case "onComplete":
                IndexedVariable indexedVariable = configData.mOnCompleteCallback;
                if (indexedVariable != null) {
                    indexedVariable.set((Object) null);
                    configData.mOnCompleteCallback = null;
                }
                IndexedVariable indexedVariable2 = configData.mOnCompleteCallbackLen;
                if (indexedVariable2 != null) {
                    indexedVariable2.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mOnCompleteCallbackLen = null;
                    break;
                }
                break;
            case "onBegin":
                IndexedVariable indexedVariable3 = configData.mOnBeginCallback;
                if (indexedVariable3 != null) {
                    indexedVariable3.set((Object) null);
                    configData.mOnBeginCallback = null;
                }
                IndexedVariable indexedVariable4 = configData.mOnBeginCallbackLen;
                if (indexedVariable4 != null) {
                    indexedVariable4.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mOnBeginCallbackLen = null;
                    break;
                }
                break;
            case "property":
                IndexedVariable indexedVariable5 = configData.mProperty;
                if (indexedVariable5 != null) {
                    indexedVariable5.set((Object) null);
                    configData.mProperty = null;
                }
                IndexedVariable indexedVariable6 = configData.mPropertyLen;
                if (indexedVariable6 != null) {
                    indexedVariable6.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mPropertyLen = null;
                    break;
                }
                break;
            case "ease":
                IndexedVariable indexedVariable7 = configData.mEase;
                if (indexedVariable7 != null) {
                    indexedVariable7.set((Object) null);
                    configData.mEase = null;
                }
                IndexedVariable indexedVariable8 = configData.mEaseLen;
                if (indexedVariable8 != null) {
                    indexedVariable8.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mEaseLen = null;
                    break;
                }
                break;
            case "fromSpeed":
                IndexedVariable indexedVariable9 = configData.mFromSpeed;
                if (indexedVariable9 != null) {
                    indexedVariable9.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mFromSpeed = null;
                    break;
                }
                break;
            case "delay":
                IndexedVariable indexedVariable10 = configData.mDelay;
                if (indexedVariable10 != null) {
                    indexedVariable10.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mDelay = null;
                    break;
                }
                break;
            case "onUpdate":
                IndexedVariable indexedVariable11 = configData.mOnUpdateCallback;
                if (indexedVariable11 != null) {
                    indexedVariable11.set((Object) null);
                    configData.mOnUpdateCallback = null;
                }
                IndexedVariable indexedVariable12 = configData.mOnUpdateCallbackLen;
                if (indexedVariable12 != null) {
                    indexedVariable12.set(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
                    configData.mOnUpdateCallbackLen = null;
                    break;
                }
                break;
        }
    }
}
