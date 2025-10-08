package z03;

import com.tencent.mm.autogen.events.LocServForNoteEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f440968d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f440968d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f440968d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f440968d = k0Var;
                }
            }
        }
        return (k0) k0Var;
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
        return Objects.equals(obj, LocServForNoteEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k0.class.getName());
    }
}
