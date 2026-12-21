package com.mibottraderpro.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import java.util.Random;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(8,13,18), panel = Color.rgb(18,27,35);
    private final int green = Color.rgb(25,209,124), white = Color.WHITE;
    private TextView signal, details, candleInfo, balance;
    private int analyzed = 0, wins = 0;
    private double virtualBalance = 10000.0;
    private final Random random = new Random();

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 28);
        root.setBackgroundColor(bg);
        scroll.addView(root);

        TextView title = text("MI BOT TRADER PRO", 25, green, true);
        root.addView(title);
        TextView subtitle = text("ANALIZADOR DEMO • BINARIAS • M1", 12, 0xFF9AAAB5, true);
        root.addView(subtitle);
        root.addView(space(18));

        LinearLayout status = card(root);
        status.addView(text("MODO DEMO ACTIVO", 15, green, true));
        balance = text("Saldo virtual: $10,000.00", 18, white, true);
        status.addView(balance);
        status.addView(text("Plataforma objetivo: Pocket Option | Sin conexión ni ejecución automática", 12, 0xFFB7C4CC, false));

        root.addView(space(14));
        LinearLayout config = card(root);
        config.addView(text("CONFIGURACIÓN", 16, white, true));
        config.addView(text("Temporalidad de análisis: 1 minuto", 14, 0xFFD4DDE2, false));
        config.addView(text("Expiración simulada: 1 minuto", 14, 0xFFD4DDE2, false));
        config.addView(text("Capital inicial: $10,000 virtuales", 14, 0xFFD4DDE2, false));
        config.addView(text("Mercados: selección manual en esta versión", 14, 0xFFD4DDE2, false));

        root.addView(space(14));
        LinearLayout analysis = card(root);
        analysis.addView(text("ANÁLISIS DE VELA", 16, white, true));
        candleInfo = text("Esperando análisis de ejemplo…", 14, 0xFFB7C4CC, false);
        analysis.addView(candleInfo);
        signal = text("SIN SEÑAL", 28, 0xFFFFC857, true);
        signal.setPadding(0, 18, 0, 8);
        analysis.addView(signal);
        details = text("Pulsa ANALIZAR para generar una simulación educativa.", 13, 0xFFB7C4CC, false);
        analysis.addView(details);

        Button analyze = new Button(this);
        analyze.setText("ANALIZAR VELA M1");
        analyze.setTextColor(Color.BLACK);
        analyze.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green));
        analyze.setOnClickListener(v -> analyzeCandle());
        root.addView(space(10));
        root.addView(analyze);

        Button reset = new Button(this);
        reset.setText("REINICIAR DEMO");
        reset.setOnClickListener(v -> {
            virtualBalance = 10000.0; analyzed = 0; wins = 0;
            balance.setText("Saldo virtual: $10,000.00");
            signal.setText("SIN SEÑAL");
            signal.setTextColor(0xFFFFC857);
            details.setText("Demo reiniciada. No se ejecutó ninguna operación.");
            candleInfo.setText("Esperando análisis de ejemplo…");
        });
        root.addView(reset);

        root.addView(space(12));
        TextView warning = text("IMPORTANTE: prototipo local con datos sintéticos. No recibe cotizaciones reales, no se conecta a Pocket Option y no envía órdenes. Las señales no predicen resultados ni garantizan ganancias.", 12, 0xFFFFC857, false);
        root.addView(warning);
        setContentView(scroll);
    }

    private void analyzeCandle() {
        // Synthetic candle only: educational demonstration, not a market feed.
        double o = 1.1000 + random.nextDouble() * 0.002;
        double c = o + (random.nextDouble() - 0.5) * 0.0012;
        double h = Math.max(o,c) + random.nextDouble() * 0.0005;
        double l = Math.min(o,c) - random.nextDouble() * 0.0005;
        double body = Math.abs(c-o), range = Math.max(0.0000001, h-l);
        double upper = h - Math.max(o,c), lower = Math.min(o,c)-l;
        boolean doji = body/range < 0.12;
        boolean impulse = body/range > 0.68;
        String pattern = doji ? "DOJI: indecisión" : impulse ? "IMPULSO: cuerpo amplio" : "Vela sin patrón fuerte";
        String direction = c > o ? "alcista" : c < o ? "bajista" : "neutral";
        analyzed++;
        candleInfo.setText(String.format(java.util.Locale.US,
            "Vela sintética #%d\\nApertura %.5f | Cierre %.5f\\nMáximo %.5f | Mínimo %.5f\\nDirección: %s\\nPatrón: %s",
            analyzed, o, c, h, l, direction, pattern));

        String result;
        if (doji) result = "ESPERAR";
        else if (impulse && c > o) result = "CALL (SIMULADO)";
        else if (impulse && c < o) result = "PUT (SIMULADO)";
        else result = "SIN SEÑAL";
        signal.setText(result);
        signal.setTextColor(result.startsWith("CALL") ? green : result.startsWith("PUT") ? 0xFFFF6B6B : 0xFFFFC857);
        details.setText("Lectura educativa: " + pattern + ". La vela aislada no confirma manipulación ni una entrada. Se requieren datos reales, contexto y validación adicional.");
    }

    private LinearLayout card(LinearLayout parent) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(16,16,16,16);
        box.setBackgroundColor(panel);
        parent.addView(box, new LinearLayout.LayoutParams(-1, -2));
        return box;
    }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setPadding(0,5,0,5);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private TextView space(int h) { TextView t = new TextView(this); t.setHeight(h); return t; }
}
