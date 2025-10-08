package zw1;

import com.eclipsesource.mmv8.V8;
import com.tencent.mm.sdk.platformtools.m2;
import cx1.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final ax1.b f447781a = new ax1.a();

    /* renamed from: b, reason: collision with root package name */
    public final List f447782b;

    public b() {
        boolean z16;
        ArrayList<bx1.a> arrayList = new ArrayList();
        this.f447782b = arrayList;
        arrayList.add(new cx1.a());
        arrayList.add(new c());
        arrayList.add(new cx1.b());
        for (bx1.a aVar : arrayList) {
            ax1.a aVar2 = (ax1.a) this.f447781a;
            V8 v86 = aVar2.f10231a;
            if (v86 == null || v86.isReleased() || aVar == null) {
                z16 = false;
            } else {
                try {
                    aVar2.f10231a.registerJavaMethod(aVar, aVar.a());
                    z16 = true;
                } catch (Throwable th6) {
                    m2.e("EdgeComputingJSScriptEngine", "[EdgeComputingJSScriptEngine] registerJsApi fail, jsApi : %s, msg : %s", aVar.a(), th6.getMessage());
                }
            }
            if (!z16) {
                m2.e("EdgeComputingScriptService", "[EdgeComputingScriptService] registerJsApi fail, jsApi : " + aVar.a(), null);
            }
        }
    }

    public void a() {
        ax1.b bVar = this.f447781a;
        if (bVar != null) {
            ax1.a aVar = (ax1.a) bVar;
            V8 v86 = aVar.f10231a;
            if (v86 != null && !v86.isReleased()) {
                try {
                    aVar.f10231a.release(true);
                } catch (Throwable th6) {
                    m2.e("EdgeComputingJSScriptEngine", "[EdgeComputingJSScriptEngine] release throw Throwable : " + th6.getMessage(), null);
                }
            }
            aVar.f10231a = null;
        }
        List list = this.f447782b;
        if (((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((bx1.a) it.next()).release();
            }
            ((ArrayList) list).clear();
        }
    }
}
