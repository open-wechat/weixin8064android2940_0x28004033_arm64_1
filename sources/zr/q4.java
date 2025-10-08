package zr;

import com.tencent.mm.plugin.scanner.EventScanCodeSheetPreloadWxaAttrs;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447131d = null;

    q4() {
    }

    @Override // zq.q
    public Object get() {
        Object o4Var = this.f447131d;
        if (o4Var == null) {
            synchronized (this) {
                o4Var = this.f447131d;
                if (o4Var == null) {
                    o4Var = new o4();
                    this.f447131d = o4Var;
                }
            }
        }
        return (o4) o4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p4.f447127a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, EventScanCodeSheetPreloadWxaAttrs.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o4.class.getName());
    }
}
