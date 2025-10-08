package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class p2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p2[] f434243d;

    static {
        p2[] p2VarArr = {new p2("LIVE_ENTER_SHOP", 0, 1), new p2("LIVE_ADD_GOODS", 1, 2), new p2("LIVE_CLICK_GOODS", 2, 3), new p2("LIVE_DELETE_GOODS", 3, 4), new p2("LIVE_SET_TOP_GOODS", 4, 5), new p2("LIVE_START_PROMOTE_GOODS", 5, 7), new p2("LIVE_FINISH_PROMOTE_GOODS", 6, 8), new p2("LIVE_CLICK_PROMOTE_GOODS", 7, 9), new p2("LIVE_CLICK_SHOPPING_ADD_PRODUCT", 8, 10), new p2("LIVE_CLICK_ISSUE_COUPON", 9, 11), new p2("LIVE_CLICK_UNISSUE_COUPON", 10, 12), new p2("LIVE_RETENTION_BUBBLE_EXPOSURE", 11, 15), new p2("LIVE_RETENTION_BUBBLE_CLICK", 12, 16), new p2("LIVE_RETENTION_ITEM_EXPOSURE", 13, 17), new p2("LIVE_RETENTION_ITEM_CLICK", 14, 18), new p2("LIVE_PRODUCT_COMMENT_EXPOSED", 15, 33), new p2("LIVE_PRODUCT_COMMENT_CLICKED", 16, 34), new p2("LIVE_PRODUCT_PROMOTE_ACTIONSHEET_EXPOSED", 17, 35), new p2("LIVE_PRODUCT_PROMOTE_ACTIONSHEET_CLICKED", 18, 36)};
        f434243d = p2VarArr;
        wh5.b.a(p2VarArr);
    }

    public p2(String str, int i16, int i17) {
    }

    public static p2 valueOf(String str) {
        return (p2) Enum.valueOf(p2.class, str);
    }

    public static p2[] values() {
        return (p2[]) f434243d.clone();
    }
}
