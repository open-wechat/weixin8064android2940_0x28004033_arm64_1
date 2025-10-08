package zm5;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile e f446330d = e.f446334o;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuffer f446331a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f446332b;

    /* renamed from: c, reason: collision with root package name */
    public final e f446333c;

    public a(Object obj, e eVar) {
        eVar = eVar == null ? f446330d : eVar;
        StringBuffer stringBuffer = new StringBuffer(512);
        this.f446331a = stringBuffer;
        this.f446333c = eVar;
        this.f446332b = obj;
        if (obj == null) {
            eVar.getClass();
            return;
        }
        if (eVar.f446338e) {
            e.d(obj);
            if (eVar.f446339f) {
                stringBuffer.append(eVar.c(obj.getClass()));
            } else {
                stringBuffer.append(obj.getClass().getName());
            }
        }
        if (eVar.f446340g) {
            e.d(obj);
            stringBuffer.append('@');
            stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        stringBuffer.append(eVar.f446341h);
        if (eVar.f446343m) {
            stringBuffer.append(eVar.f446344n);
        }
    }

    public String toString() {
        e eVar = this.f446333c;
        StringBuffer stringBuffer = this.f446331a;
        Object obj = this.f446332b;
        if (obj == null) {
            eVar.getClass();
            stringBuffer.append("<null>");
        } else {
            eVar.getClass();
            int length = stringBuffer.length();
            int length2 = eVar.f446344n.length();
            if (length > 0 && length2 > 0 && length >= length2) {
                boolean z16 = false;
                int i16 = 0;
                while (true) {
                    if (i16 >= length2) {
                        z16 = true;
                        break;
                    }
                    if (stringBuffer.charAt((length - 1) - i16) != eVar.f446344n.charAt((length2 - 1) - i16)) {
                        break;
                    }
                    i16++;
                }
                if (z16) {
                    stringBuffer.setLength(length - length2);
                }
            }
            stringBuffer.append(eVar.f446342i);
            e.e(obj);
        }
        return stringBuffer.toString();
    }
}
