package yc2;

import com.tencent.mm.plugin.appbrand.jsapi.o6;
import com.tencent.rtmp.TXLiveConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u3 {
    public static final u3 A;
    public static final u3 B;
    public static final u3 C;
    public static final u3 D;
    public static final u3 E;
    public static final u3 F;
    public static final u3 G;
    public static final u3 H;
    public static final u3 I;

    /* renamed from: J, reason: collision with root package name */
    public static final u3 f434606J;
    public static final u3 K;
    public static final u3 L;
    public static final u3 M;
    public static final u3 N;
    public static final u3 P;
    public static final u3 Q;
    public static final u3 R;
    public static final u3 S;
    public static final u3 T;
    public static final u3 U;
    public static final u3 V;
    public static final u3 W;
    public static final u3 X;
    public static final u3 Y;
    public static final u3 Z;

    /* renamed from: e, reason: collision with root package name */
    public static final u3 f434607e;

    /* renamed from: f, reason: collision with root package name */
    public static final u3 f434608f;

    /* renamed from: g, reason: collision with root package name */
    public static final u3 f434609g;

    /* renamed from: h, reason: collision with root package name */
    public static final u3 f434610h;

    /* renamed from: i, reason: collision with root package name */
    public static final u3 f434611i;

    /* renamed from: l1, reason: collision with root package name */
    public static final u3 f434612l1;

    /* renamed from: m, reason: collision with root package name */
    public static final u3 f434613m;

    /* renamed from: n, reason: collision with root package name */
    public static final u3 f434614n;

    /* renamed from: o, reason: collision with root package name */
    public static final u3 f434615o;

    /* renamed from: p, reason: collision with root package name */
    public static final u3 f434616p;

    /* renamed from: p0, reason: collision with root package name */
    public static final u3 f434617p0;

    /* renamed from: p1, reason: collision with root package name */
    public static final u3 f434618p1;

    /* renamed from: q, reason: collision with root package name */
    public static final u3 f434619q;

    /* renamed from: q1, reason: collision with root package name */
    public static final /* synthetic */ u3[] f434620q1;

    /* renamed from: r, reason: collision with root package name */
    public static final u3 f434621r;

    /* renamed from: s, reason: collision with root package name */
    public static final u3 f434622s;

    /* renamed from: t, reason: collision with root package name */
    public static final u3 f434623t;

    /* renamed from: u, reason: collision with root package name */
    public static final u3 f434624u;

    /* renamed from: v, reason: collision with root package name */
    public static final u3 f434625v;

    /* renamed from: w, reason: collision with root package name */
    public static final u3 f434626w;

    /* renamed from: x, reason: collision with root package name */
    public static final u3 f434627x;

    /* renamed from: x0, reason: collision with root package name */
    public static final u3 f434628x0;

    /* renamed from: y, reason: collision with root package name */
    public static final u3 f434629y;

    /* renamed from: y0, reason: collision with root package name */
    public static final u3 f434630y0;

    /* renamed from: z, reason: collision with root package name */
    public static final u3 f434631z;

    /* renamed from: d, reason: collision with root package name */
    public final int f434632d;

    static {
        u3 u3Var = new u3("CommerceActionBubbleTipShow", 0, 1);
        f434607e = u3Var;
        u3 u3Var2 = new u3("CommerceActionBubbleTipClick", 1, 2);
        f434608f = u3Var2;
        u3 u3Var3 = new u3("CommerceActionShoppingButtonClick", 2, 3);
        f434609g = u3Var3;
        u3 u3Var4 = new u3("CommerceActionGoodsOrderButtonClick", 3, 4);
        f434610h = u3Var4;
        u3 u3Var5 = new u3("CommerceActionGoodsItemClick", 4, 5);
        f434611i = u3Var5;
        u3 u3Var6 = new u3("CommerceActionPurchaseButtonClick", 5, 6);
        f434613m = u3Var6;
        u3 u3Var7 = new u3("CommerceActionGoodsItemShow", 6, 7);
        f434614n = u3Var7;
        u3 u3Var8 = new u3("CommerceActionBubbleTipClose", 7, 8);
        f434615o = u3Var8;
        u3 u3Var9 = new u3("CommerceActionAnchorCloseBubble", 8, 9);
        f434616p = u3Var9;
        u3 u3Var10 = new u3("CommerceActionExitHalfPage", 9, 10);
        f434619q = u3Var10;
        u3 u3Var11 = new u3("CommerceActionCouponBubbleShow", 10, 1003);
        f434621r = u3Var11;
        u3 u3Var12 = new u3("CommerceActionCouponBubbleClick", 11, 1004);
        f434622s = u3Var12;
        u3 u3Var13 = new u3("CommerceActionCouponHalfPageShow", 12, 1005);
        f434623t = u3Var13;
        u3 u3Var14 = new u3("CommerceActionCouponHalfPageClick", 13, 1006);
        f434624u = u3Var14;
        u3 u3Var15 = new u3("CommerceActionPlayRecordClick", 14, 1007);
        u3 u3Var16 = new u3("CommerceActionEnterPlayRecordUI", 15, 1008);
        f434625v = u3Var16;
        u3 u3Var17 = new u3("CommerceActionExitPlayRecordUI", 16, 1009);
        f434626w = u3Var17;
        u3 u3Var18 = new u3("CommerceActionPlayRecordUIEnterShop", 17, 1010);
        f434627x = u3Var18;
        u3 u3Var19 = new u3("CommerceActionHotSellExpose", 18, 1001);
        f434629y = u3Var19;
        u3 u3Var20 = new u3("CommerceActionEntranceExpose", 19, 1002);
        f434631z = u3Var20;
        u3 u3Var21 = new u3("CommerceActionShopWindowExpose", 20, 1011);
        A = u3Var21;
        u3 u3Var22 = new u3("CommerceActionShopWindowClick", 21, 1012);
        B = u3Var22;
        u3 u3Var23 = new u3("CommerceActionNoticeCouponExpose", 22, 1013);
        u3 u3Var24 = new u3("CommerceActionNoticeCouponClick", 23, 1014);
        u3 u3Var25 = new u3("CommerceActionCouponExpose", 24, 1016);
        C = u3Var25;
        u3 u3Var26 = new u3("CommerceActionCouponClick", 25, 1017);
        D = u3Var26;
        u3 u3Var27 = new u3("CommerceActionShoppingEntranceExposed", 26, 1018);
        E = u3Var27;
        u3 u3Var28 = new u3("CommerceActionRetentionBubbleExposure", 27, TXLiveConstants.PUSH_EVT_ROOM_OUT);
        u3 u3Var29 = new u3("CommerceActionRetentionBubbleClick", 28, TXLiveConstants.PUSH_EVT_ROOM_USERLIST);
        u3 u3Var30 = new u3("CommerceActionRetentionItemExposure", 29, TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER);
        u3 u3Var31 = new u3("CommerceActionRetentionItemClick", 30, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED);
        u3 u3Var32 = new u3("CommerceActionMilestoneLotteryExpose", 31, 1023);
        u3 u3Var33 = new u3("CommerceActionMilestoneLotteryClick", 32, 1024);
        u3 u3Var34 = new u3("CommerceActionShopIconChange", 33, 1029);
        F = u3Var34;
        u3 u3Var35 = new u3("CommerceActionOrderTipsShown", 34, 1036);
        G = u3Var35;
        u3 u3Var36 = new u3("CommerceActionSkuItemExposed", 35, 1037);
        H = u3Var36;
        u3 u3Var37 = new u3("CommerceActionSkuItemClicked", 36, 1038);
        I = u3Var37;
        u3 u3Var38 = new u3("CommerceActionSkuLoadMoreItemExposed", 37, i51.h.CTRL_INDEX);
        f434606J = u3Var38;
        u3 u3Var39 = new u3("CommerceActionSkuLoadMoreItemClicked", 38, 1040);
        K = u3Var39;
        u3 u3Var40 = new u3("CommerceActionShoppingLabelClicked", 39, 1042);
        L = u3Var40;
        u3 u3Var41 = new u3("CommerceActionHotSaleNotificationExposed", 40, 1043);
        M = u3Var41;
        u3 u3Var42 = new u3("CommerceActionHotSaleNotificationClicked", 41, 1044);
        N = u3Var42;
        u3 u3Var43 = new u3("CommerceActionShoppingListHotSellExpose", 42, 1045);
        P = u3Var43;
        u3 u3Var44 = new u3("CommerceActionShoppingListCarouselInfoExpose", 43, 1046);
        Q = u3Var44;
        u3 u3Var45 = new u3("CommerceActionShoppingHotSaleCommentExpose", 44, 1047);
        R = u3Var45;
        u3 u3Var46 = new u3("CommerceActionShoppingHotSaleCommentClick", 45, 1048);
        S = u3Var46;
        u3 u3Var47 = new u3("CommerceActionProductionAskClicked", 46, 1049);
        T = u3Var47;
        u3 u3Var48 = new u3("CommerceActionShoppingListDuration", 47, 1053);
        U = u3Var48;
        u3 u3Var49 = new u3("CommerceActionCouponBubbleExposed", 48, 1054);
        V = u3Var49;
        u3 u3Var50 = new u3("CommerceActionCouponBubbleClicked", 49, 1055);
        W = u3Var50;
        u3 u3Var51 = new u3("CommerceActionCouponCardExposed", 50, u51.s.CTRL_INDEX);
        X = u3Var51;
        u3 u3Var52 = new u3("CommerceActionCouponCardClaim", 51, 1057);
        Y = u3Var52;
        u3 u3Var53 = new u3("CommerceActionCouponCardGoToUse", 52, 1058);
        u3 u3Var54 = new u3("CommerceActionSearchBtnExposed", 53, e41.n.CTRL_INDEX);
        Z = u3Var54;
        u3 u3Var55 = new u3("CommerceActionSearchBtnClicked", 54, w51.d.CTRL_INDEX);
        f434617p0 = u3Var55;
        u3 u3Var56 = new u3("CommerceActionSearchSucceed", 55, 1061);
        f434628x0 = u3Var56;
        u3 u3Var57 = new u3("CommerceActionSearchPageClosed", 56, 1062);
        f434630y0 = u3Var57;
        u3 u3Var58 = new u3("CommerceActionTailExposed", 57, 1066);
        u3 u3Var59 = new u3("CommerceActionTailClicked", 58, 1067);
        u3 u3Var60 = new u3("CommerceActionPairingItemExposed", 59, 1068);
        u3 u3Var61 = new u3("CommerceActionPairingTagClicked", 60, 1069);
        u3 u3Var62 = new u3("CommerceActionPairingBtnClicked", 61, 1070);
        u3 u3Var63 = new u3("CommerceActionPresentButtonExposed", 62, 1073);
        f434612l1 = u3Var63;
        u3 u3Var64 = new u3("CommerceActionPresentButtonClicked", 63, 1074);
        f434618p1 = u3Var64;
        u3[] u3VarArr = {u3Var, u3Var2, u3Var3, u3Var4, u3Var5, u3Var6, u3Var7, u3Var8, u3Var9, u3Var10, u3Var11, u3Var12, u3Var13, u3Var14, u3Var15, u3Var16, u3Var17, u3Var18, u3Var19, u3Var20, u3Var21, u3Var22, u3Var23, u3Var24, u3Var25, u3Var26, u3Var27, u3Var28, u3Var29, u3Var30, u3Var31, u3Var32, u3Var33, u3Var34, u3Var35, u3Var36, u3Var37, u3Var38, u3Var39, u3Var40, u3Var41, u3Var42, u3Var43, u3Var44, u3Var45, u3Var46, u3Var47, u3Var48, u3Var49, u3Var50, u3Var51, u3Var52, u3Var53, u3Var54, u3Var55, u3Var56, u3Var57, u3Var58, u3Var59, u3Var60, u3Var61, u3Var62, u3Var63, u3Var64, new u3("CommerceActionBulkBuyExposed", 64, 1080), new u3("CommerceActionBulkBuyClicked", 65, 1081), new u3("CommerceActionBulkBuyBubbleExposed", 66, 1082), new u3("CommerceActionBulkBuyBubbleClicked", 67, o6.CTRL_INDEX)};
        f434620q1 = u3VarArr;
        wh5.b.a(u3VarArr);
    }

    public u3(String str, int i16, int i17) {
        this.f434632d = i17;
    }

    public static u3 valueOf(String str) {
        return (u3) Enum.valueOf(u3.class, str);
    }

    public static u3[] values() {
        return (u3[]) f434620q1.clone();
    }
}
