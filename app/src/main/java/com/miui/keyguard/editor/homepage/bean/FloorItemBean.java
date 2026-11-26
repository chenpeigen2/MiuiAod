package com.miui.keyguard.editor.homepage.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloorItemBean.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FloorItemBean {
    public final Integer desc;
    public final int floor;
    public Boolean isLoop;
    public int itemType;
    public final List items;
    public int selectPosition;
    public final Integer title;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloorItemBean)) {
            return false;
        }
        FloorItemBean floorItemBean = (FloorItemBean) obj;
        return this.floor == floorItemBean.floor && Intrinsics.areEqual(this.title, floorItemBean.title) && Intrinsics.areEqual(this.desc, floorItemBean.desc) && Intrinsics.areEqual(this.items, floorItemBean.items);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.floor) * 31;
        Integer num = this.title;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.desc;
        return ((hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "FloorItemBean(floor=" + this.floor + ", title=" + this.title + ", desc=" + this.desc + ", items=" + this.items + ")";
    }

    public FloorItemBean(int i, Integer num, Integer num2, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.floor = i;
        this.title = num;
        this.desc = num2;
        this.items = items;
        this.selectPosition = -1;
        this.isLoop = Boolean.TRUE;
        this.itemType = 2;
    }

    public final int getFloor() {
        return this.floor;
    }

    public final Integer getTitle() {
        return this.title;
    }

    public final List getItems() {
        return this.items;
    }

    public final int getSelectPosition() {
        return this.selectPosition;
    }

    public final void setSelectPosition(int i) {
        this.selectPosition = i;
    }

    public final void setLoop(Boolean bool) {
        this.isLoop = bool;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }
}
