package zr;

import com.tencent.mm.autogen.events.AppBrandOuterMenuClickReportEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447018d = null;

    b4() {
    }

    @Override // zq.q
    public Object get() {
        Object z3Var = this.f447018d;
        if (z3Var == null) {
            synchronized (this) {
                z3Var = this.f447018d;
                if (z3Var == null) {
                    z3Var = new z3();
                    this.f447018d = z3Var;
                }
            }
        }
        return (z3) z3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a4.f447007a;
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
        return Objects.equals(obj, AppBrandOuterMenuClickReportEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z3.class.getName());
    }
}
