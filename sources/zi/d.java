package zi;

import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum d implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f444941d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f444941d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f444941d;
                if (bVar == null) {
                    bVar = new b();
                    this.f444941d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c.f444938a;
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
        return Objects.equals(obj, "acc_strike_newxml");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b.class.getName());
    }
}
