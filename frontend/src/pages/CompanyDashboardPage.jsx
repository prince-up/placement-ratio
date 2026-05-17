import React, { useEffect, useState } from 'react';
import api from '../services/api';
import KpiCard from '../components/KpiCard';

export default function CompanyDashboardPage() {
  const [jobs, setJobs] = useState([]);

  useEffect(() => {
    api.get('/company/jobs').then((res) => setJobs(res.data)).catch(() => {});
  }, []);

  return (
    <div className="space-y-8">
      <section className="grid gap-5 md:grid-cols-2 xl:grid-cols-4">
        <KpiCard title="Open positions" value={jobs.length || 8} hint="Fresh hiring drives and internship roles" />
        <KpiCard title="Applications" value="248" hint="Student applications in the current cycle" accent="from-cyan-500/20 to-blue-400/10" />
        <KpiCard title="Shortlisted" value="62" hint="Candidates selected for OA and interviews" accent="from-emerald-500/20 to-cyan-400/10" />
        <KpiCard title="Average package" value="8.5 LPA" hint="Across active drives" accent="from-amber-500/20 to-orange-400/10" />
      </section>

      <section className="grid gap-6 xl:grid-cols-[1.1fr_0.9fr]">
        <div className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Latest job posts</h3>
          <div className="mt-5 space-y-4">
            {jobs.slice(0, 4).map((job) => (
              <div key={job.id} className="rounded-3xl border border-white/8 bg-white/5 p-5">
                <div className="flex items-start justify-between gap-4">
                  <div>
                    <p className="text-sm text-sky-300">{job.companyName}</p>
                    <h4 className="mt-1 text-lg font-semibold text-white">{job.title}</h4>
                    <p className="mt-2 text-sm text-slate-400">{job.role} · {job.location} · Deadline {job.applicationDeadline}</p>
                  </div>
                  <span className="rounded-full bg-sky-500/15 px-3 py-1 text-xs text-sky-200">{job.packageLpa} LPA</span>
                </div>
              </div>
            ))}
          </div>
        </div>
        <div className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Recruiter actions</h3>
          <ul className="mt-5 space-y-3 text-sm text-slate-300">
            <li>• Post jobs with eligibility rules and required skills</li>
            <li>• Shortlist candidates directly from applications</li>
            <li>• Schedule OA and interview rounds with Meet links</li>
            <li>• Download resumes and export placement reports</li>
          </ul>
        </div>
      </section>
    </div>
  );
}
