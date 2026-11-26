package com.miui.maml.elements;

import androidx.collection.ArraySet;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import com.miui.maml.folme.ConfigValue;
import java.util.ArrayList;
import miuix.animation.utils.EaseManager;
import miuix.animation.utils.EaseManager.EaseStyle;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class FolmeConfigElement extends ConfigElement {
   public static final String TAG_NAME = "FolmeConfig";
   private ArrayList<FolmeConfigElement.ConfigData> mConfigs;

   public FolmeConfigElement(Element var1, ScreenElementRoot var2) {
      super(var1, var2);
      ArrayList var6 = new ArrayList();
      this.mConfigs = var6;
      var6.add(this.getConfigData(var1));
      NodeList var5 = var1.getChildNodes();
      int var4 = var5.getLength();

      for (int var3 = 0; var3 < var4; var3++) {
         if (var5.item(var3).getNodeType() == 1) {
            Element var7 = (Element)var5.item(var3);
            if ("Special".equals(var7.getTagName())) {
               this.mConfigs.add(this.getConfigData(var7));
            }
         }
      }
   }

   private FolmeConfigElement.ConfigData getConfigData(Element var1) {
      FolmeConfigElement.ConfigData var2 = new FolmeConfigElement.ConfigData(FolmeConfigElement.this);
      var2.mEaseExp = Expression.buildMultiple(this.getVariables(), var1.getAttribute("ease"));
      var2.mFromSpeedExp = Expression.build(this.getVariables(), var1.getAttribute("fromSpeed"));
      var2.mDelayExp = Expression.build(this.getVariables(), var1.getAttribute("delay"));
      var2.mOnBeginCallbackExp = Expression.buildMultiple(this.getVariables(), var1.getAttribute("onBegin"));
      var2.mOnCompleteCallbackExp = Expression.buildMultiple(this.getVariables(), var1.getAttribute("onComplete"));
      var2.mOnUpdateCallbackExp = Expression.buildMultiple(this.getVariables(), var1.getAttribute("onUpdate"));
      var2.mPropertyExp = Expression.buildMultiple(this.getVariables(), var1.getAttribute("property"));
      return var2;
   }

   private EaseStyle getEaseFromExpressions(Expression[] var1) {
      if (var1 != null && var1.length > 0) {
         Expression var5 = var1[0];
         if (var5 != null) {
            int var3 = (int)var5.evaluate();
            int var4 = var1.length;
            int var2 = 1;
            float[] var9 = new float[var4 - 1];

            for (int var8 = var1.length; var2 < var8; var2++) {
               Expression var6 = var1[var2];
               if (var6 != null) {
                  var9[var2 - 1] = (float)var6.evaluate();
               } else {
                  var9[var2 - 1] = 0.0F;
               }
            }

            try {
               return EaseManager.getStyle(var3, var9);
            } catch (Exception var7) {
               var7.printStackTrace();
            }
         }
      }

      return null;
   }

   private void getStrFromExpToSet(Expression[] var1, ArraySet var2) {
      var2.clear();
      if (var1 != null && var1.length > 0) {
         for (Expression var5 : var1) {
            if (var5 != null) {
               var2.add(var5.evaluateStr());
            }
         }
      }
   }

   public void evaluateConfigValue() {
      super.mTempValueList.clear();
      int var2 = this.mConfigs.size();

      for (int var1 = 0; var1 < var2; var1++) {
         ConfigValue var4 = new ConfigValue();
         FolmeConfigElement.ConfigData var3 = this.mConfigs.get(var1);
         Expression var5 = var3.mDelayExp;
         if (var5 != null) {
            var4.mDelay = (long)var5.evaluate();
         }

         var5 = var3.mFromSpeedExp;
         if (var5 != null) {
            var4.mFromSpeed = (float)((long)var5.evaluate());
            var4.mHasFromSpeed = true;
         }

         var4.mEase = this.getEaseFromExpressions(var3.mEaseExp);
         this.getStrFromExpToSet(var3.mPropertyExp, var4.mRelatedProperty);
         this.getStrFromExpToSet(var3.mOnBeginCallbackExp, var4.mOnBeginCallback);
         this.getStrFromExpToSet(var3.mOnCompleteCallbackExp, var4.mOnCompleteCallback);
         this.getStrFromExpToSet(var3.mOnUpdateCallbackExp, var4.mOnUpdateCallback);
         super.mTempValueList.add(var4);
      }
   }

   public class ConfigData {
      public Expression mDelayExp;
      public Expression[] mEaseExp;
      public Expression mFromSpeedExp;
      public Expression[] mOnBeginCallbackExp;
      public Expression[] mOnCompleteCallbackExp;
      public Expression[] mOnUpdateCallbackExp;
      public Expression[] mPropertyExp;
      final FolmeConfigElement this$0;

      private ConfigData(FolmeConfigElement var1) {
         this.this$0 = var1;
      }
   }
}
