package yh0;

import android.opengl.EGLContext;
import oh5.f0;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x f436935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar) {
        super(0);
        this.f436935d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        x xVar = this.f436935d;
        EGLContext eGLContext = ((p) xVar.f436889b).getEGLContext();
        f0 f0Var2 = f0.f319900a;
        if (eGLContext != null) {
            ah0.v.V(new v(xVar, eGLContext));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var != null) {
            return f0Var2;
        }
        throw new RuntimeException("EGL context con not be null");
    }
}
