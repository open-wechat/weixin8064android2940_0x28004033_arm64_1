package yj4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;

/* loaded from: classes9.dex */
public abstract class e {

    /* renamed from: a */
    public static int f437407a;

    /* renamed from: b */
    public static final int f437408b;

    /* renamed from: c */
    public static final int f437409c;

    /* renamed from: d */
    public static final int f437410d;

    /* renamed from: e */
    public static final int f437411e;

    /* renamed from: f */
    public static final int f437412f;

    /* renamed from: g */
    public static final int f437413g;

    /* renamed from: h */
    public static final float f437414h;

    static {
        int iC = nk.c(a3.f181960a);
        m2.j("MicroMsg.BagIndicatorController", "getNavigationBarHeight height:%d", Integer.valueOf(iC));
        f437407a = iC;
        f437408b = nk.h(a3.f181960a);
        f437409c = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.ay);
        f437410d = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aej);
        f437411e = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aei);
        a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aeg);
        a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aef);
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aee);
        f437412f = dimensionPixelSize;
        int dimensionPixelSize2 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aed);
        f437413g = dimensionPixelSize2;
        f437414h = dimensionPixelSize2 / dimensionPixelSize;
    }
}
