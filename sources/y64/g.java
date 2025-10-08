package y64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class g implements s64.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f432423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f432424b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f432425c;

    public g(v vVar, h hVar, long j16) {
        this.f432423a = vVar;
        this.f432424b = hVar;
        this.f432425c = j16;
    }

    @Override // s64.u
    public void a(int i16) {
        v vVar = this.f432423a;
        if (i16 == 0) {
            m2.j(vVar.f432459b, "requestVideoData requestDataRet:" + i16 + " requestLength:" + this.f432425c, null);
            return;
        }
        m2.s(vVar.f432459b, "requestedResource() requestVideoData fail, ret:" + i16 + ' ' + this, null);
        this.f432424b.f432430h = false;
    }
}
