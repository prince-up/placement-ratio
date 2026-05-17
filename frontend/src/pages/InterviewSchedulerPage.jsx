import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { useAuth } from '../context/AuthContext';
import toast from 'react-hot-toast';

export default function InterviewSchedulerPage() {
  const { user } = useAuth();
  const isStudent = user?.role === 'ROLE_STUDENT';
  const [jobs, setJobs] = useState([]);
  const [form, setForm] = useState({ enrollmentNo: '', jobId: '', scheduledAt: '', meetingLink: '', interviewerName: '', roundName: 'Technical' });
  const [interviews, setInterviews] = useState([]);

  const load = async () => {
    try {
      const { data } = await api.get(isStudent ? '/student/interviews' : '/interviews');
      setInterviews(data);
    } catch {
      setInterviews([]);
    }
  };

  const loadJobs = async () => {
    if (isStudent) {
      setJobs([]);
      return;
    }

    try {
      const { data } = await api.get('/company/jobs');
      setJobs(data);
    } catch {
      setJobs([]);
    }
  };

  useEffect(() => {
    load();
    loadJobs();
  }, []);

  const submit = async (event) => {
    event.preventDefault();
    try {
      const jobId = Number(form.jobId);
      const scheduledAt = new Date(form.scheduledAt);

      if (!form.enrollmentNo.trim() || !form.jobId || Number.isNaN(jobId) || !form.scheduledAt || Number.isNaN(scheduledAt.getTime())) {
        toast.error('Select a job, enter a registration number, and choose a valid schedule time');
        return;
      }

      await api.post('/interviews/by-registration', {
        ...form,
        jobId,
        scheduledAt: scheduledAt.toISOString(),
      });
      toast.success('Interview scheduled');
      load();
    } catch (error) {
      const message = error?.response?.data?.message;
      const detail = Array.isArray(message) ? message.join(', ') : message;
      toast.error(detail || 'Scheduling failed');
    }
  };

  return (
    <div className="grid gap-6 xl:grid-cols-[0.95fr_1.05fr]">
      {!isStudent && (
        <form onSubmit={submit} className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Interview scheduler</h3>
          <p className="mt-2 text-sm text-slate-400">Schedule by registration number and job id so the student portal can auto-display the interview.</p>
          <div className="mt-5 space-y-4">
            <input className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Registration number" value={form.enrollmentNo} onChange={(e) => setForm({ ...form, enrollmentNo: e.target.value })} />
            <select className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" value={form.jobId} onChange={(e) => setForm({ ...form, jobId: e.target.value })}>
              <option value="">Select a job</option>
              {jobs.map((job) => (
                <option key={job.id} value={job.id}>
                  #{job.id} - {job.title} ({job.companyName})
                </option>
              ))}
            </select>
            <input type="datetime-local" className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" value={form.scheduledAt} onChange={(e) => setForm({ ...form, scheduledAt: e.target.value })} />
            <input className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Google Meet link" value={form.meetingLink} onChange={(e) => setForm({ ...form, meetingLink: e.target.value })} />
            <input className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Interviewer name" value={form.interviewerName} onChange={(e) => setForm({ ...form, interviewerName: e.target.value })} />
            <select className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" value={form.roundName} onChange={(e) => setForm({ ...form, roundName: e.target.value })}>
              <option>Technical</option>
              <option>HR</option>
              <option>Managerial</option>
            </select>
          </div>
          <button className="mt-5 rounded-2xl bg-sky-500 px-5 py-3 font-semibold text-white">Schedule</button>
        </form>
      )}
      <div className="glass-panel rounded-[28px] p-6">
        <h3 className="font-display text-2xl font-bold">{isStudent ? 'Your interviews' : 'Upcoming interviews'}</h3>
        <div className="mt-5 space-y-4">
          {interviews.map((interview) => (
            <div key={interview.id} className="rounded-3xl border border-white/8 bg-white/5 p-5">
              <div className="flex items-start justify-between">
                <div>
                  <div className="text-sm text-sky-300">Application #{interview.applicationId}</div>
                  <div className="mt-1 text-lg font-semibold">{interview.roundName}</div>
                  <div className="text-sm text-slate-400">{new Date(interview.scheduledAt).toLocaleString()}</div>
                </div>
                <div className="flex flex-col items-end gap-2">
                  <span className="rounded-full bg-emerald-500/15 px-3 py-1 text-xs text-emerald-200">{interview.approvalStatus}</span>
                  <span className="rounded-full bg-white/10 px-3 py-1 text-xs text-slate-200">{interview.status}</span>
                </div>
              </div>
              <div className="mt-3 flex flex-wrap items-center gap-3 text-sm text-slate-300">
                <span className="break-all">{interview.meetingLink || 'Link pending'}</span>
                {interview.meetingLink && (
                  <a
                    href={interview.meetingLink}
                    target="_blank"
                    rel="noreferrer"
                    className="rounded-2xl bg-sky-500 px-4 py-2 text-sm font-semibold text-white hover:bg-sky-400"
                  >
                    Join meeting
                  </a>
                )}
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
