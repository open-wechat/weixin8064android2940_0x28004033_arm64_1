package zr;

import com.tencent.mm.autogen.events.ReceiveMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447117d = null;

    o5() {
    }

    @Override // zq.q
    public Object get() {
        Object m5Var = this.f447117d;
        if (m5Var == null) {
            synchronized (this) {
                m5Var = this.f447117d;
                if (m5Var == null) {
                    m5Var = new m5();
                    this.f447117d = m5Var;
                }
            }
        }
        return (m5) m5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n5.f447113a;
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
        return Objects.equals(obj, ReceiveMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m5.class.getName());
    }
}
