package zf;

import com.tencent.maas.model.MJSpatialInfo;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final MJSpatialInfo f444483a;

    /* renamed from: b, reason: collision with root package name */
    public final int f444484b;

    public d(MJSpatialInfo mJSpatialInfo, int i16) {
        this.f444483a = mJSpatialInfo;
        this.f444484b = i16;
    }

    public int getIndex() {
        return this.f444484b;
    }

    public MJSpatialInfo getSpatialInfo() {
        return this.f444483a;
    }
}
