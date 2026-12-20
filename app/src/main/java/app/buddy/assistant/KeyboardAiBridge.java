package app.buddy.assistant;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

/**
 * Public bridge for keyboard AI to use Buddy's configured providers/models separately from chat.
 * Exposes only what's needed for a direct text-generation call.
 */
public final class KeyboardAiBridge {
    private KeyboardAiBridge() {}

    public static String listProvidersJson(Context c) {
        JSONArray out = new JSONArray();
        List<Providers.P> all = Providers.all();
        for (Providers.P p : all) {
            if (p == null || p.off) continue;
            try {
                JSONObject o = new JSONObject();
                o.put("id", p.id);
                o.put("name", p.name == null || p.name.isEmpty() ? p.id : p.name);
                o.put("openai", p.openai == null ? "" : p.openai);
                o.put("anthropic", p.anthropic == null ? "" : p.anthropic);
                o.put("model", p.defaultModel());
                JSONArray models = new JSONArray();
                JSONArray offered = p.offered();
                for (int i = 0; i < offered.length(); i++) {
                    JSONObject m = offered.optJSONObject(i);
                    if (m == null) continue;
                    String id = m.optString("id", "").trim();
                    if (!id.isEmpty()) models.put(id);
                }
                o.put("models", models);
                o.put("local", p.local());
                o.put("hasKey", Secrets.get(c, Providers.secretName(p.id)) != null);
                out.put(o);
            } catch (Exception ignored) {}
        }
        return out.toString();
    }

    public static String getProviderJson(Context c, String id) {
        Providers.P p = Providers.find(id);
        if (p == null) return null;
        try {
            JSONObject o = new JSONObject();
            o.put("id", p.id);
            o.put("name", p.name == null || p.name.isEmpty() ? p.id : p.name);
            o.put("openai", p.openai == null ? "" : p.openai);
            o.put("anthropic", p.anthropic == null ? "" : p.anthropic);
            o.put("model", p.defaultModel());
            o.put("local", p.local());
            o.put("hasKey", Secrets.get(c, Providers.secretName(p.id)) != null);
            JSONArray models = new JSONArray();
            JSONArray offered = p.offered();
            for (int i = 0; i < offered.length(); i++) {
                JSONObject m = offered.optJSONObject(i);
                if (m == null) continue;
                String mid = m.optString("id", "").trim();
                if (!mid.isEmpty()) models.put(mid);
            }
            o.put("models", models);
            return o.toString();
        } catch (Exception e) {
            return null;
        }
    }

    public static String getProviderKey(Context c, String id) {
        String key = Secrets.get(c, Providers.secretName(id));
        return key == null ? "" : key;
    }
}
