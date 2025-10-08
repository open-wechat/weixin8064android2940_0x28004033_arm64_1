package yc2;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class t4 extends LinkedHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final int f434563d;

    public t4(int i16) {
        this.f434563d = i16;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        return super.size() > this.f434563d;
    }
}
