import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Bar, BarChart, CartesianGrid, Legend, ResponsiveContainer, Tooltip, XAxis, YAxis, Pie, PieChart, Cell } from 'recharts';

const placementData = [
  { name: 'CSE', value: 84 },
  { name: 'ECE', value: 68 },
  { name: 'ME', value: 52 },
  { name: 'IT', value: 78 },
];

const pieColors = ['#38bdf8', '#22c55e', '#f59e0b', '#8b5cf6'];

export default function AnalyticsPage() {
  const [summary, setSummary] = useState(null);

  useEffect(() => {
    api.get('/analytics/summary').then((res) => setSummary(res.data)).catch(() => {});
  }, []);

  return (
    <div className="space-y-8">
      <section className="grid gap-6 xl:grid-cols-[1.2fr_0.8fr]">
        <div className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Placement trends</h3>
          <div className="mt-6 h-[340px]">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={placementData}>
                <CartesianGrid strokeDasharray="3 3" stroke="rgba(148,163,184,0.18)" vertical={false} />
                <XAxis dataKey="name" stroke="#94a3b8" />
                <YAxis stroke="#94a3b8" />
                <Tooltip contentStyle={{ background: '#0f172a', borderRadius: 16, border: '1px solid rgba(255,255,255,0.08)' }} />
                <Legend />
                <Bar dataKey="value" fill="#38bdf8" radius={[16, 16, 0, 0]} />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </div>
        <div className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Package distribution</h3>
          <div className="mt-6 h-[340px]">
            <ResponsiveContainer width="100%" height="100%">
              <PieChart>
                <Pie data={summary?.packageDistribution || [{ range: '0-5 LPA', count: 12 }, { range: '5-10 LPA', count: 8 }, { range: '10+ LPA', count: 4 }]} dataKey="count" nameKey="range" innerRadius={72} outerRadius={120} paddingAngle={4}>
                  {(summary?.packageDistribution || placementData).map((entry, index) => <Cell key={entry.name || entry.range} fill={pieColors[index % pieColors.length]} />)}
                </Pie>
                <Tooltip contentStyle={{ background: '#0f172a', borderRadius: 16, border: '1px solid rgba(255,255,255,0.08)' }} />
              </PieChart>
            </ResponsiveContainer>
          </div>
        </div>
      </section>

      <section className="glass-panel rounded-[28px] p-6">
        <h3 className="font-display text-2xl font-bold">Department analytics</h3>
        <div className="mt-5 grid gap-4 md:grid-cols-2 xl:grid-cols-4">
          {(summary?.departmentWiseAnalytics || placementData).map((item) => (
            <div key={item.name || item.department} className="rounded-3xl border border-white/8 bg-white/5 p-5">
              <div className="text-sm text-slate-400">{item.department || item.name}</div>
              <div className="mt-2 text-3xl font-bold text-white">{item.placed || item.value}</div>
            </div>
          ))}
        </div>
      </section>
    </div>
  );
}
