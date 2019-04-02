package com.appzilla.autokartz.API;

public class Api {

    //GET
    public static final String CATEGORIES="http://phpstack-166169-785087.cloudwaysapps.com/api/v1/categories/home?expand=subcategory,adbanner,products";
    public static final String BANNER_IMAGE_ROUTE="http://phpstack-166169-785087.cloudwaysapps.com/admin/uploads/images/category/promotional/";

    //GET
    public static final String Hot_DEALS="http://phpstack-166169-785087.cloudwaysapps.com/api/v1/shops/hotdeals";
    public static final String HOT_DEALS_PRODUCTS_IMAGE_ROUTE="http://phpstack-166169-785087.cloudwaysapps.com/admin/uploads/main_products/";

    //GET {slug} Product Slug
    public static final String PRODUCT_DETAILS="http://phpstack-166169-785087.cloudwaysapps.com/api/v1/products/details/{slug}?expand=relatedproducts,youmayalsolike";


    //GET {slug} Product Slug
    public static final String PRODUCT_LIST_CAR_DETAILS=" http://phpstack-166169-785087.cloudwaysapps.com/api/v1/products/details/{slug}?expand=relatedproducts,youmayalsolike";


//
//    public static final String Hot_DEALS="";
//    public static final String Hot_DEALS="";
//    public static final String Hot_DEALS="";

}

