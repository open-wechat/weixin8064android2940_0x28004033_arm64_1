package yt4;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f439644d = null;

    i1() {
    }

    @Override // zq.q
    public Object get() {
        Object h1Var = this.f439644d;
        if (h1Var == null) {
            synchronized (this) {
                h1Var = this.f439644d;
                if (h1Var == null) {
                    h1Var = new h1();
                    this.f439644d = h1Var;
                }
            }
        }
        return (h1) h1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h1.class.getName());
    }
}
