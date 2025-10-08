package yy0;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class f0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n70.a0 f440408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f440409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f440410c;

    public f0(n70.a0 a0Var, String str, String str2) {
        this.f440408a = a0Var;
        this.f440409b = str;
        this.f440410c = str2;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        n70.a0 a0Var = this.f440408a;
        if (a0Var != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            String str2 = this.f440409b;
            if (zIsEmpty) {
                a0Var.b(str2, this.f440410c);
            } else {
                a0Var.a(str2, str);
            }
        }
    }
}
