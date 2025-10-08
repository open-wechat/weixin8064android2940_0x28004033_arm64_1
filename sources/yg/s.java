package yg;

import com.eclipsesource.mmv8.Platform;

/* loaded from: classes11.dex */
public class s implements dh.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f436492a;

    public s(w wVar) {
        this.f436492a = wVar;
    }

    @Override // dh.e2
    public dh.f2 a(String str) {
        String str2;
        xg.f0 f0Var = this.f436492a.f436284a;
        f0Var.getClass();
        try {
            str2 = (String) f0Var.f423269i.call();
        } catch (Exception unused) {
            str2 = Platform.UNKNOWN;
        }
        return new dh.f2(str2);
    }
}
