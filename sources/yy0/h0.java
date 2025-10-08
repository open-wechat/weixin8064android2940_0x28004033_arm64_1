package yy0;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class h0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n70.a0 f440421a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f440422b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f440423c;

    public h0(n70.a0 a0Var, String str, String str2) {
        this.f440421a = a0Var;
        this.f440422b = str;
        this.f440423c = str2;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        n70.a0 a0Var = this.f440421a;
        if (a0Var != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            String str2 = this.f440422b;
            if (zIsEmpty) {
                a0Var.b(str2, this.f440423c);
            } else {
                a0Var.a(str2, str);
            }
        }
    }
}
