package zz2;

import com.tencent.mm.plugin.webview.core.i3;
import com.tencent.mm.plugin.webview.core.w0;
import com.tencent.mm.plugin.webview.core.x0;
import com.tencent.mm.plugin.webview.stub.v0;
import gj4.m;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public class b implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f448450a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f448451b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f448452c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f448453d;

    public b(d dVar, m mVar, d dVar2, int i16) {
        this.f448453d = dVar;
        this.f448450a = mVar;
        this.f448451b = dVar2;
        this.f448452c = i16;
    }

    @Override // com.tencent.mm.plugin.webview.core.x0
    public void a(w0 w0Var) {
        i3 i3Var = (i3) w0Var;
        v0 v0Var = i3Var.f171823d.f171834g;
        o.d(v0Var);
        m mVar = this.f448450a;
        mVar.f247435m = v0Var;
        try {
            v0 v0Var2 = i3Var.f171823d.f171834g;
            o.d(v0Var2);
            v0Var2.Re(new c(this.f448453d, mVar, this.f448451b), this.f448452c);
        } catch (Exception unused) {
        }
        mVar.z0(true);
    }

    @Override // com.tencent.mm.plugin.webview.core.x0
    public boolean b() {
        return false;
    }
}
