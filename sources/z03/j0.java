package z03;

import com.tencent.mm.autogen.events.GetStaticMapEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f440963d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object i0Var = this.f440963d;
        if (i0Var == null) {
            synchronized (this) {
                i0Var = this.f440963d;
                if (i0Var == null) {
                    i0Var = new i0();
                    this.f440963d = i0Var;
                }
            }
        }
        return (i0) i0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, GetStaticMapEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i0.class.getName());
    }
}
