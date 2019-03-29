package com.appzilla.autokartz.API;

public class Api {

    //GET
    public static final String CATEGORIES="http://phpstack-166169-785087.cloudwaysapps.com/api/v1/categories/home?expand=subcategory,adbanner,products";

    //GET
    public static final String Hot_DEALS="http://phpstack-166169-785087.cloudwaysapps.com/api/v1/shops/hotdeals";

    //GET {slug} Product Slug
    public static final String PRODUCT_DETAILS="http://phpstack-166169-785087.cloudwaysapps.com/api/v1/products/details/{slug}?expand=relatedproducts,youmayalsolike";


    //GET {slug} Product Slug
    public static final String PRODUCT_LIST_CAR_DETAILS=" http://phpstack-166169-785087.cloudwaysapps.com/api/v1/products/details/{slug}?expand=relatedproducts,youmayalsolike";

//
//    public static final String Hot_DEALS="";
//    public static final String Hot_DEALS="";
//    public static final String Hot_DEALS="";

}

