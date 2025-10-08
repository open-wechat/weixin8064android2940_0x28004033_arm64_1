package zq;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.app.o5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class g {

    /* renamed from: a */
    public static final h[] f446837a = {null};

    /* renamed from: b */
    public static dv4.a f446838b;

    /* renamed from: c */
    public static Application f446839c;

    public static boolean a(Class cls, Object obj, o oVar) {
        ArrayList arrayList = new ArrayList(16);
        for (q qVar : ((c) f(cls)).all()) {
            if (qVar.hasKey(obj) && d(f446839c, qVar)) {
                arrayList.add(qVar);
            }
        }
        if (arrayList.size() <= 1) {
            if (arrayList.size() == 1) {
                return oVar.a((n) ((q) arrayList.get(0)).get());
            }
            return false;
        }
        throw new IllegalStateException("More than one extension was registered on key '" + obj + "': " + arrayList);
    }

    public static boolean b(Class cls, o oVar) {
        for (q qVar : ((c) f(cls)).all()) {
            if (d(f446839c, qVar) && oVar.a((n) qVar.get())) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(Class cls, Object obj, o oVar) {
        for (q qVar : ((c) f(cls)).all()) {
            if (qVar.hasKey(obj) && d(f446839c, qVar) && oVar.a((n) qVar.get())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(android.content.Context r1, zq.q r2) {
        /*
            boolean r1 = e(r1, r2)
            r0 = 0
            if (r1 != 0) goto L8
            return r0
        L8:
            java.lang.String r1 = "accountAware"
            java.lang.Object r1 = r2.getQualifierAttribute(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r2 = 1
            if (r1 == 0) goto L34
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L34
            dv4.a r1 = zq.g.f446838b
            if (r1 == 0) goto L30
            boolean r1 = rg0.j1.h()
            if (r1 == 0) goto L2b
            boolean r1 = rg0.j1.a()
            if (r1 == 0) goto L2b
            r1 = r2
            goto L2c
        L2b:
            r1 = r0
        L2c:
            if (r1 == 0) goto L30
            r1 = r2
            goto L31
        L30:
            r1 = r0
        L31:
            if (r1 != 0) goto L34
            return r0
        L34:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: zq.g.d(android.content.Context, zq.q):boolean");
    }

    public static boolean e(Context context, q qVar) {
        Object qualifierAttribute = qVar.getQualifierAttribute("onProcess");
        if (qualifierAttribute == null) {
            return true;
        }
        if (qualifierAttribute instanceof o5) {
            return ((o5) qualifierAttribute).matches(context);
        }
        if (!(qualifierAttribute instanceof List)) {
            throw new IllegalStateException("Unexpected 'onProcess' value type '" + qualifierAttribute.getClass().getName() + "' of '" + qVar + "'");
        }
        List list = (List) qualifierAttribute;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((o5) it.next()).matches(context)) {
                return true;
            }
        }
        return false;
    }

    public static i f(Class cls) {
        h[] hVarArr = f446837a;
        if (hVarArr[0] == null) {
            synchronized (hVarArr) {
                if (hVarArr[0] == null) {
                    throw new IllegalStateException("Please call init(...) first.");
                }
            }
        }
        return new c(((f2) hVarArr[0]).a(cls));
    }

    public static q g(Class cls, Object obj) {
        int i16 = 0;
        q qVar = null;
        for (q qVar2 : ((c) f(cls)).all()) {
            if (qVar2.hasKey(obj)) {
                i16++;
                if (qVar == null) {
                    qVar = qVar2;
                }
            }
        }
        if (i16 <= 1) {
            return qVar;
        }
        throw new IllegalStateException("More than one implementation of unique-expected extendable interface: ".concat(cls.getName()));
    }
}
