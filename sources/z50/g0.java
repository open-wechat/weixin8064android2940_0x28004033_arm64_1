package z50;

import com.tencent.mm.autogen.events.MusicActionEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f441949d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f441949d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f441949d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f441949d = e0Var;
                }
            }
        }
        return (e0) e0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f0.f441946a;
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
        return Objects.equals(obj, MusicActionEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e0.class.getName());
    }
}
