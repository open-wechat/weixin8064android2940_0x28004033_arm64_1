package yy0;

import com.tencent.mm.platformtools.ExportFileUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes15.dex */
public class d0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f440391a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f4.a f440392b;

    public d0(Callable callable, f4.a aVar) {
        this.f440391a = callable;
        this.f440392b = aVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        c0 c0Var = new c0(this, (Boolean) obj);
        Executor executor = i6.m.f267159g;
        i6.n nVar = new i6.n();
        try {
            ((i6.e) executor).execute(new i6.l(null, nVar, c0Var));
        } catch (Exception e16) {
            nVar.a(new i6.i(e16));
        }
        b0 b0Var = new b0(this);
        Executor executor2 = ExportFileUtil.f68221a;
        if (executor2 == null) {
            executor2 = i6.m.f267160h;
        }
        nVar.f267166a.a(b0Var, executor2, null).a(new a0(this), i6.m.f267160h, null);
    }
}
