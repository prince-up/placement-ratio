import React, { useEffect, useState } from 'react';
import api from '../services/api';
import KpiCard from '../components/KpiCard';
import { Area, AreaChart, CartesianGrid, ResponsiveContainer, Tooltip, XAxis, YAxis } from 'recharts';
import toast from 'react-hot-toast';

const chartData = [
  { name: 'Mon', interviews: 2, applications: 5 },
  { name: 'Tue', interviews: 3, applications: 7 },
  { name: 'Wed', interviews: 4, applications: 8 },
  { name: 'Thu', interviews: 5, applications: 10 },
  { name: 'Fri', interviews: 3, applications: 9 },
];

export default function StudentDashboardPage() {
  const [profile, setProfile] = useState(null);
  const [jobs, setJobs] = useState([]);
  const [interviews, setInterviews] = useState([]);

  useEffect(() => {
    api.get('/student/profile').then((res) => setProfile(res.data)).catch(() => {});
    api.get('/jobs').then((res) => setJobs(res.data.slice(0, 4))).catch(() => {});
    api.get('/student/interviews').then((res) => setInterviews(res.data)).catch(() => {});
  }, []);

  return (
    <div className="space-y-8">
      <section className="grid gap-5 md:grid-cols-2 xl:grid-cols-4">
        <KpiCard title="AI Resume Score" value={`${profile?.resumeScore ?? 89}%`} hint="ATS optimized against live job descriptions" />
        <KpiCard title="Eligible Jobs" value={jobs.length || 18} hint="Matched by CGPA, backlogs, branch, and skills" accent="from-cyan-500/20 to-blue-400/10" />
        <KpiCard title="Interviews Cleared" value="12" hint="Track OA and interview progression" accent="from-emerald-500/20 to-cyan-400/10" />
        <KpiCard title="Leaderboard Rank" value={`#${profile?.ranking ?? 12}`} hint="Placement ranking across the batch" accent="from-amber-500/20 to-orange-400/10" />
      </section>

      <section className="grid gap-6 xl:grid-cols-[1.45fr_0.9fr]">
        <div className="glass-panel rounded-[28px] p-6">
          <div className="mb-6 flex items-center justify-between">
            <div>
              <h3 className="font-display text-2xl font-bold">Placement progress timeline</h3>
              <p className="text-sm text-slate-400">Applications and interviews across the week</p>
            </div>
            <span className="rounded-full border border-emerald-400/20 bg-emerald-400/10 px-3 py-1 text-xs text-emerald-200">Live</span>
          </div>
          <div className="h-[320px]">
            <ResponsiveContainer width="100%" height="100%">
              <AreaChart data={chartData}>
                <defs>
                  <linearGradient id="studentArea" x1="0" y1="0" x2="0" y2="1">
                    <stop offset="5%" stopColor="#38bdf8" stopOpacity={0.6} />
                    <stop offset="95%" stopColor="#38bdf8" stopOpacity={0.05} />
                  </linearGradient>
                </defs>
                <CartesianGrid strokeDasharray="3 3" stroke="rgba(148,163,184,0.18)" vertical={false} />
                <XAxis dataKey="name" stroke="#94a3b8" />
                <YAxis stroke="#94a3b8" />
                <Tooltip contentStyle={{ background: '#0f172a', border: '1px solid rgba(255,255,255,0.08)', borderRadius: 16 }} />
                <Area type="monotone" dataKey="applications" stroke="#38bdf8" fill="url(#studentArea)" strokeWidth={2} />
              </AreaChart>
            </ResponsiveContainer>
          </div>
        </div>

        <div className="space-y-6">
          <div className="glass-panel rounded-[28px] p-6">
            <h3 className="font-display text-xl font-bold">Profile snapshot</h3>
            <div className="mt-4 space-y-3 text-sm text-slate-300">
              <div className="flex justify-between"><span>Student</span><span className="text-white">{profile?.fullName || 'Demo Student'}</span></div>
              <div className="flex justify-between"><span>Registration No.</span><span className="text-white">{profile?.enrollmentNo || 'N/A'}</span></div>
              <div className="flex justify-between"><span>Branch</span><span className="text-white">{profile?.branch || 'CSE'}</span></div>
              <div className="flex justify-between"><span>CGPA</span><span className="text-white">{profile?.cgpa || '8.9'}</span></div>
              <div className="flex justify-between"><span>Skills</span><span className="text-white">Java, Spring Boot, React</span></div>
            </div>
          </div>
          <div className="glass-panel rounded-[28px] p-6">
            <h3 className="font-display text-xl font-bold">Upcoming interviews</h3>
            <div className="mt-4 space-y-3 text-sm text-slate-300">
              {interviews.length === 0 && <div className="rounded-2xl border border-white/8 bg-white/5 px-4 py-3 text-slate-400">No interviews scheduled yet.</div>}
              {interviews.map((interview) => (
                <div key={interview.id} className="rounded-2xl border border-white/8 bg-white/5 px-4 py-3">
                  <div className="flex items-center justify-between gap-4">
                    <div>
                      <div className="font-medium text-white">{interview.roundName}</div>
                      <div className="text-xs text-slate-400 break-all">{interview.meetingLink || 'Link pending'}</div>
                    </div>
                    <div className="flex flex-col items-end gap-1">
                      <span className="text-emerald-300">{interview.approvalStatus}</span>
                      {interview.meetingLink ? (
                        <a href={interview.meetingLink} target="_blank" rel="noreferrer" className="text-xs font-semibold text-sky-300 hover:text-sky-200">
                          Join meeting
                        </a>
                      ) : (
                        <span className="text-xs text-slate-500">Join pending</span>
                      )}
                    </div>
                  </div>
                  <div className="mt-2 text-xs text-slate-400">{new Date(interview.scheduledAt).toLocaleString()}</div>
                </div>
              ))}
            </div>
          </div>
        </div>
      </section>
    </div>
  );
}
