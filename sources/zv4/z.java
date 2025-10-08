package zv4;

import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import rd5.t0;
import rd5.u0;
import wk5.i0;

/* loaded from: classes8.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f447768a = new z();

    public final void a(int i16, int i17, String projectId, String str, int i18, UDRConstants$UDRResourceScene type, wv4.i iVar) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(type, "type");
        UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene = UDRConstants$UDRResourceScene.PeriodCheck;
        if ((type == uDRConstants$UDRResourceScene || type == UDRConstants$UDRResourceScene.BugFixCDN) && !(type == uDRConstants$UDRResourceScene && i0.w(projectId, "wxalite", false))) {
            return;
        }
        u0 u0Var = t0.f344539d;
        ((t0) u0Var).h(new w(iVar, i16, i17, projectId, str, i18, type), "UDRUtil#Fail#" + projectId + '#' + str);
    }

    public final void b(String projectId, String name, int i16, UDRConstants$UDRResourceScene type, wv4.i iVar) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(type, "type");
        UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene = UDRConstants$UDRResourceScene.PeriodCheck;
        if ((type == uDRConstants$UDRResourceScene || type == UDRConstants$UDRResourceScene.BugFixCDN) && !(type == uDRConstants$UDRResourceScene && i0.w(projectId, "wxalite", false))) {
            return;
        }
        u0 u0Var = t0.f344539d;
        ((t0) u0Var).h(new y(iVar, projectId, name, i16, type), "UDRUtil#Success#" + projectId + '#' + name);
    }
}
