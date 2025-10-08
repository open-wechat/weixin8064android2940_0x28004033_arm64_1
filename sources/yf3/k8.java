package yf3;

/* loaded from: classes7.dex */
public class k8 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a9 f435698a;

    public k8(a9 a9Var) {
        this.f435698a = a9Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "OpenLiteApp fail", null);
        this.f435698a.e();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "OpenLiteApp success", null);
    }
}
