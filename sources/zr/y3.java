package zr;

import com.tencent.mm.autogen.events.AppBrandGetServiceUnreadCountEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447184d = null;

    y3() {
    }

    @Override // zq.q
    public Object get() {
        Object w3Var = this.f447184d;
        if (w3Var == null) {
            synchronized (this) {
                w3Var = this.f447184d;
                if (w3Var == null) {
                    w3Var = new w3();
                    this.f447184d = w3Var;
                }
            }
        }
        return (w3) w3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x3.f447180a;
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
        return Objects.equals(obj, AppBrandGetServiceUnreadCountEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w3.class.getName());
    }
}
