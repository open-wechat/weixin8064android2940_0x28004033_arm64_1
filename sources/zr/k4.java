package zr;

import com.tencent.mm.autogen.events.AppBrandVoipCheckIsDeviceUsingEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447088d = null;

    k4() {
    }

    @Override // zq.q
    public Object get() {
        Object i4Var = this.f447088d;
        if (i4Var == null) {
            synchronized (this) {
                i4Var = this.f447088d;
                if (i4Var == null) {
                    i4Var = new i4();
                    this.f447088d = i4Var;
                }
            }
        }
        return (i4) i4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j4.f447085a;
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
        return Objects.equals(obj, AppBrandVoipCheckIsDeviceUsingEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i4.class.getName());
    }
}
