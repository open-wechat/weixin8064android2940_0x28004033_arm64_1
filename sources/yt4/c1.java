package yt4;

import android.app.Activity;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;

/* loaded from: classes8.dex */
public final class c1 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f439575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f439576b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f439577c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f439578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f439579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f439580f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f439581g;

    public c1(g0 g0Var, m0 m0Var, e1 e1Var, Activity activity, String str, String str2, int i16) {
        this.f439575a = g0Var;
        this.f439576b = m0Var;
        this.f439577c = e1Var;
        this.f439578d = activity;
        this.f439579e = str;
        this.f439580f = str2;
        this.f439581g = i16;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        BusinessStackRecorder.f182699f.b().a("com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT", this.f439575a.name());
        boolean z16 = true;
        if (iArr != null) {
            int length = iArr.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                if (iArr[i17] == -1) {
                    z16 = false;
                    break;
                }
                i17++;
            }
        }
        if (z16) {
            this.f439577c.vb(this.f439578d, this.f439579e, this.f439580f, this.f439581g, this.f439576b);
        } else {
            this.f439576b.a(i0.SYSTEM_REFUSE);
        }
    }
}
