package zr;

import com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447170d = null;

    v5() {
    }

    @Override // zq.q
    public Object get() {
        Object t5Var = this.f447170d;
        if (t5Var == null) {
            synchronized (this) {
                t5Var = this.f447170d;
                if (t5Var == null) {
                    t5Var = new t5();
                    this.f447170d = t5Var;
                }
            }
        }
        return (t5) t5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u5.f447157a;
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
        return Objects.equals(obj, ShouldShowAppBrandEntranceInFindMoreEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t5.class.getName());
    }
}
