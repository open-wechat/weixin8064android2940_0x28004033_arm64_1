package zt3;

import android.util.ArrayMap;
import bv3.b0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class d implements Map {

    /* renamed from: d */
    public final Map f447405d;

    public d() {
        this.f447405d = new ArrayMap();
    }

    public Object a(String str, Object obj) {
        SnsMethodCalculate.markStartTimeMs("opt", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        try {
            Object obj2 = ((ArrayMap) this.f447405d).get(str);
            if (obj2 != null) {
                SnsMethodCalculate.markEndTimeMs("opt", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
                return obj2;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("opt", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return obj;
    }

    public Object b(String str, Object obj) {
        SnsMethodCalculate.markStartTimeMs("put", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        if (str == null || obj == null) {
            SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
            return null;
        }
        Object objPut = ((ArrayMap) this.f447405d).put(str, obj);
        SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return objPut;
    }

    @Override // java.util.Map
    public void clear() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        ((ArrayMap) this.f447405d).clear();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("containsKey", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        boolean zContainsKey = false;
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("containsKey", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
            return false;
        }
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("existKey", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        if (str != null) {
            zContainsKey = ((ArrayMap) this.f447405d).containsKey(str);
            SnsMethodCalculate.markEndTimeMs("existKey", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        } else {
            SnsMethodCalculate.markEndTimeMs("existKey", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        }
        SnsMethodCalculate.markEndTimeMs("containsKey", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return zContainsKey;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        SnsMethodCalculate.markStartTimeMs("containsValue", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        boolean zContainsValue = ((ArrayMap) this.f447405d).containsValue(obj);
        SnsMethodCalculate.markEndTimeMs("containsValue", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return zContainsValue;
    }

    @Override // java.util.Map
    public Set entrySet() {
        SnsMethodCalculate.markStartTimeMs("entrySet", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        Set setEntrySet = ((ArrayMap) this.f447405d).entrySet();
        SnsMethodCalculate.markEndTimeMs("entrySet", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return setEntrySet;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
            return null;
        }
        Object obj2 = ((ArrayMap) this.f447405d).get(obj);
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return obj2;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        SnsMethodCalculate.markStartTimeMs("isEmpty", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        boolean zIsEmpty = ((ArrayMap) this.f447405d).isEmpty();
        SnsMethodCalculate.markEndTimeMs("isEmpty", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return zIsEmpty;
    }

    @Override // java.util.Map
    public Set keySet() {
        SnsMethodCalculate.markStartTimeMs("keySet", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        Set setKeySet = ((ArrayMap) this.f447405d).keySet();
        SnsMethodCalculate.markEndTimeMs("keySet", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return setKeySet;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("put", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        Object objB = b((String) obj, obj2);
        SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return objB;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        SnsMethodCalculate.markStartTimeMs("putAll", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        if (b0.f(map)) {
            ((ArrayMap) this.f447405d).putAll(map);
        }
        SnsMethodCalculate.markEndTimeMs("putAll", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        SnsMethodCalculate.markStartTimeMs("remove", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        if (obj instanceof String) {
            ((ArrayMap) this.f447405d).remove(obj);
        }
        SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return null;
    }

    @Override // java.util.Map
    public int size() {
        SnsMethodCalculate.markStartTimeMs("size", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        int size = ((ArrayMap) this.f447405d).size();
        SnsMethodCalculate.markEndTimeMs("size", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return size;
    }

    @Override // java.util.Map
    public Collection values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        Collection collectionValues = ((ArrayMap) this.f447405d).values();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.clicker.ObjectMap");
        return collectionValues;
    }

    public d(String str, Object obj) {
        ArrayMap arrayMap = new ArrayMap();
        this.f447405d = arrayMap;
        arrayMap.put(str, obj);
    }
}
