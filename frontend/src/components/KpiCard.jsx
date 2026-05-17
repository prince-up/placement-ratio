import React from 'react';

export default function KpiCard({ title, value, hint, accent = 'from-sky-500/20 to-cyan-400/10' }) {
  return (
    <div className={`glass-panel rounded-[26px] border border-white/10 bg-gradient-to-br ${accent} p-5 shadow-glow`}>
      <p className="text-sm text-slate-300">{title}</p>
      <div className="mt-3 text-3xl font-bold text-white">{value}</div>
      <p className="mt-2 text-sm text-slate-400">{hint}</p>
    </div>
  );
}
