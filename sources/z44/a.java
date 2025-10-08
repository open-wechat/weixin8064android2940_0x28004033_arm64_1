package z44;

import androidx.lifecycle.y;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class a {
    public static final void a(s1 s1Var, n1 scene, y yVar, u0 u0Var) {
        o.g(s1Var, "<this>");
        o.g(scene, "scene");
        if (yVar != null && u0Var != null) {
            s1Var.q(scene.getType(), yVar, u0Var);
        } else if (u0Var != null) {
            s1Var.a(scene.getType(), u0Var);
        }
        s1Var.g(scene);
    }
}
