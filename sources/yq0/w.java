package yq0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class w extends x {

    /* renamed from: i, reason: collision with root package name */
    public static final w f438650i;

    /* renamed from: b, reason: collision with root package name */
    public final String f438651b;

    /* renamed from: c, reason: collision with root package name */
    public final String f438652c;

    /* renamed from: d, reason: collision with root package name */
    public final String f438653d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f438654e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f438655f;

    /* renamed from: g, reason: collision with root package name */
    public MJBeautyAdjustmentDesc f438656g;

    /* renamed from: h, reason: collision with root package name */
    public MJBeautyAdjustmentDesc f438657h;

    static {
        String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.n1f);
        kotlin.jvm.internal.o.f(strJ, "getString(...)");
        f438650i = new w("", strJ, "", false, false, true, null, null, 208, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(String id6, String name, String thumbnailURL, boolean z16, boolean z17, boolean z18, MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc2, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        z17 = (i16 & 16) != 0 ? false : z17;
        z18 = (i16 & 32) != 0 ? false : z18;
        mJBeautyAdjustmentDesc = (i16 & 64) != 0 ? null : mJBeautyAdjustmentDesc;
        mJBeautyAdjustmentDesc2 = (i16 & 128) != 0 ? null : mJBeautyAdjustmentDesc2;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(thumbnailURL, "thumbnailURL");
        super(z16, null);
        this.f438651b = id6;
        this.f438652c = name;
        this.f438653d = thumbnailURL;
        this.f438654e = z17;
        this.f438655f = z18;
        this.f438656g = mJBeautyAdjustmentDesc;
        this.f438657h = mJBeautyAdjustmentDesc2;
    }

    public final boolean a() {
        return this == f438650i;
    }
}
