package com.miui.maml;

import com.miui.maml.elements.BitmapProvider;
import com.miui.maml.elements.ScreenElement;
import org.w3c.dom.Element;

public abstract class ObjectFactory {
   public abstract String getName();

   public abstract ObjectFactory getOld();

   public abstract void setOld(ObjectFactory var1);

   public abstract static class ActionCommandFactory extends ObjectFactory.ObjectFactoryBase<ObjectFactory.ActionCommandFactory> {
      public static final String NAME = "ActionCommand";

      public ActionCommandFactory() {
         super("ActionCommand");
      }

      public final ActionCommand create(ScreenElement var1, Element var2) {
         ActionCommand var3 = this.doCreate(var1, var2);
         if (var3 != null) {
            return var3;
         } else {
            ObjectFactory var4 = super.mOld;
            return var4 == null ? null : ((ObjectFactory.ActionCommandFactory)var4).create(var1, var2);
         }
      }

      public abstract ActionCommand doCreate(ScreenElement var1, Element var2);
   }

   public abstract static class BitmapProviderFactory extends ObjectFactory.ObjectFactoryBase<ObjectFactory.BitmapProviderFactory> {
      public static final String NAME = "BitmapProvider";

      public BitmapProviderFactory() {
         super("BitmapProvider");
      }

      public final BitmapProvider create(ScreenElementRoot var1, String var2) {
         BitmapProvider var3 = this.doCreate(var1, var2);
         if (var3 != null) {
            return var3;
         } else {
            ObjectFactory var4 = super.mOld;
            return var4 == null ? null : ((ObjectFactory.BitmapProviderFactory)var4).create(var1, var2);
         }
      }

      public abstract BitmapProvider doCreate(ScreenElementRoot var1, String var2);
   }

   public abstract static class ObjectFactoryBase<T extends ObjectFactory> extends ObjectFactory {
      private String mName;
      protected T mOld;

      public ObjectFactoryBase(String var1) {
         this.mName = var1;
      }

      @Override
      public String getName() {
         return this.mName;
      }

      @Override
      public T getOld() {
         return this.mOld;
      }

      @Override
      public void setOld(ObjectFactory var1) {
         this.mOld = (T)var1;
      }
   }
}
