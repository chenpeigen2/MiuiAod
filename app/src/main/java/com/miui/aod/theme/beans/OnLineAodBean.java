package com.miui.aod.theme.beans;

import java.util.List;

/* loaded from: classes.dex */
public class OnLineAodBean {
    private String cardType;
    private int cardTypeOrdinal;
    private String cardUuid;
    private int index;
    private int productCount;
    private int productCountPerCard;
    private List<ProductsBean> products;
    private String subTitle;
    private String subjectUuid;
    private String title;
    private String trackId;

    public String getCardType() {
        return this.cardType;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public int getCardTypeOrdinal() {
        return this.cardTypeOrdinal;
    }

    public void setCardTypeOrdinal(int i) {
        this.cardTypeOrdinal = i;
    }

    public String getCardUuid() {
        return this.cardUuid;
    }

    public void setCardUuid(String str) {
        this.cardUuid = str;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public int getProductCount() {
        return this.productCount;
    }

    public void setProductCount(int i) {
        this.productCount = i;
    }

    public int getProductCountPerCard() {
        return this.productCountPerCard;
    }

    public void setProductCountPerCard(int i) {
        this.productCountPerCard = i;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public String getSubjectUuid() {
        return this.subjectUuid;
    }

    public void setSubjectUuid(String str) {
        this.subjectUuid = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getTrackId() {
        return this.trackId;
    }

    public void setTrackId(String str) {
        this.trackId = str;
    }

    public List<ProductsBean> getProducts() {
        return this.products;
    }

    public void setProducts(List<ProductsBean> list) {
        this.products = list;
    }

    public static class ProductsBean {
        private String imageUrl;
        private boolean like;
        private int likeCount;
        private String name;
        private String productType;
        private String productUuid;
        private String trackId;
        private String uuid;

        public String getImageUrl() {
            return this.imageUrl;
        }

        public void setImageUrl(String str) {
            this.imageUrl = str;
        }

        public boolean isLike() {
            return this.like;
        }

        public void setLike(boolean z) {
            this.like = z;
        }

        public int getLikeCount() {
            return this.likeCount;
        }

        public void setLikeCount(int i) {
            this.likeCount = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getProductType() {
            return this.productType;
        }

        public void setProductType(String str) {
            this.productType = str;
        }

        public String getProductUuid() {
            return this.productUuid;
        }

        public void setProductUuid(String str) {
            this.productUuid = str;
        }

        public String getTrackId() {
            return this.trackId;
        }

        public void setTrackId(String str) {
            this.trackId = str;
        }

        public String getUuid() {
            return this.uuid;
        }

        public void setUuid(String str) {
            this.uuid = str;
        }
    }
}
