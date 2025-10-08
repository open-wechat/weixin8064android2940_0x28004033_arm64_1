package yy0;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class v implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n70.a0 f440495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f440496b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f440497c;

    public v(n70.a0 a0Var, String str, String str2) {
        this.f440495a = a0Var;
        this.f440496b = str;
        this.f440497c = str2;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        n70.a0 a0Var = this.f440495a;
        if (a0Var != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            String str2 = this.f440496b;
            if (zIsEmpty) {
                a0Var.b(str2, this.f440497c);
            } else {
                a0Var.a(str2, str);
            }
        }
    }
}
