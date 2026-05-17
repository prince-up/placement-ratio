import React, { useEffect, useState } from 'react';
import api from '../services/api';
import KpiCard from '../components/KpiCard';
import toast from 'react-hot-toast';

export default function AdminDashboardPage() {
  const [summary, setSummary] = useState(null);
  const [pendingInterviews, setPendingInterviews] = useState([]);

  useEffect(() => {
    api.get('/analytics/summary').then((res) => setSummary(res.data)).catch(() => {});
    api.get('/admin/interviews/pending').then((res) => setPendingInterviews(res.data)).catch(() => {});
  }, []);

  const refreshPending = async () => {
    try {
      const { data } = await api.get('/admin/interviews/pending');
      setPendingInterviews(data);
    } catch {
      setPendingInterviews([]);
    }
  };

  const approve = async (id) => {
    try {
      await api.post(`/admin/interviews/${id}/approve`);
      toast.success('Interview approved');
      refreshPending();
    } catch {
      toast.error('Approval failed');
    }
  };

  const reject = async (id) => {
    try {
      await api.post(`/admin/interviews/${id}/reject`);
      toast.success('Interview rejected');
      refreshPending();
    } catch {
      toast.error('Rejection failed');
    }
  };

  return (
    <div className="space-y-8">
      <section className="grid gap-5 md:grid-cols-2 xl:grid-cols-4">
        <KpiCard title="Placement percentage" value={`${summary?.placementPercentage ?? 78}%`} hint="College-wide placement conversion" />
        <KpiCard title="Highest package" value={`${summary?.highestPackage ?? 25} LPA`} hint="Top offer across all drives" accent="from-cyan-500/20 to-blue-400/10" />
        <KpiCard title="Students placed" value={summary?.placedStudents ?? 142} hint="Approved offers to date" accent="from-emerald-500/20 to-cyan-400/10" />
        <KpiCard title="Active companies" value={summary?.activeCompanies ?? 36} hint="Recruiters in the pipeline" accent="from-amber-500/20 to-orange-400/10" />
      </section>

      <section className="grid gap-6 xl:grid-cols-[1.3fr_0.7fr]">
        <div className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Admin control center</h3>
          <div className="mt-5 grid gap-4 md:grid-cols-2">
            {['Approve companies', 'Manage drives', 'Export PDF/Excel', 'Send announcements', 'Track department stats', 'Monitor ranking trends'].map((item) => (
              <div key={item} className="rounded-3xl border border-white/8 bg-white/5 p-4 text-slate-300">{item}</div>
            ))}
          </div>
        </div>
        <div className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Recent activity</h3>
          <div className="mt-5 space-y-3 text-sm text-slate-300">
            <div className="rounded-2xl border border-white/8 bg-white/5 p-4">Infosys hiring drive approved</div>
            <div className="rounded-2xl border border-white/8 bg-white/5 p-4">105 students crossed CGPA filter</div>
            <div className="rounded-2xl border border-white/8 bg-white/5 p-4">Placement report exported to Excel</div>
          </div>
        </div>
      </section>

      <section className="glass-panel rounded-[28px] p-6">
        <h3 className="font-display text-2xl font-bold">Interview approvals</h3>
        <p className="mt-2 text-sm text-slate-400">Approve referral or interview schedules before they appear in the student portal.</p>
        <div className="mt-5 space-y-4">
          {pendingInterviews.length === 0 && <div className="rounded-2xl border border-white/8 bg-white/5 p-4 text-slate-400">No pending interviews.</div>}
          {pendingInterviews.map((interview) => (
            <div key={interview.id} className="rounded-3xl border border-white/8 bg-white/5 p-5">
              <div className="flex flex-wrap items-center justify-between gap-4">
                <div>
                  <div className="text-sm text-sky-300">Application #{interview.applicationId}</div>
                  <div className="mt-1 text-lg font-semibold text-white">{interview.roundName}</div>
                  <div className="text-sm text-slate-400">{new Date(interview.scheduledAt).toLocaleString()}</div>
                  <div className="mt-1 text-xs text-slate-500">Status: {interview.approvalStatus}</div>
                </div>
                <div className="flex gap-2">
                  <button onClick={() => approve(interview.id)} className="rounded-2xl bg-emerald-500 px-4 py-2 text-sm font-semibold text-white">Approve</button>
                  <button onClick={() => reject(interview.id)} className="rounded-2xl bg-rose-500 px-4 py-2 text-sm font-semibold text-white">Reject</button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </section>
    </div>
  );
}
