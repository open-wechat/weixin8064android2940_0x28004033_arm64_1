package zr;

import com.tencent.mm.autogen.events.SaveLocationForAppBrandReportEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447146d = null;

    s5() {
    }

    @Override // zq.q
    public Object get() {
        Object q5Var = this.f447146d;
        if (q5Var == null) {
            synchronized (this) {
                q5Var = this.f447146d;
                if (q5Var == null) {
                    q5Var = new q5();
                    this.f447146d = q5Var;
                }
            }
        }
        return (q5) q5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r5.f447139a;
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
        return Objects.equals(obj, SaveLocationForAppBrandReportEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q5.class.getName());
    }
}
