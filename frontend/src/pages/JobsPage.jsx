import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { useAuth } from '../context/AuthContext';
import toast from 'react-hot-toast';

const savedJobsKey = 'spms_saved_jobs';

export default function JobsPage() {
  const { user } = useAuth();
  const [jobs, setJobs] = useState([]);
  const [applications, setApplications] = useState([]);
  const [savedJobs, setSavedJobs] = useState(() => {
    try {
      return JSON.parse(localStorage.getItem(savedJobsKey) || '[]');
    } catch {
      return [];
    }
  });
  const [form, setForm] = useState({ title: '', role: '', packageLpa: '', location: '', applicationDeadline: '', branchCriteria: '', minCgpa: '', maxBacklogs: '', description: '', jobType: 'Full-time', oaLink: '', requiredSkills: 'Java, Spring Boot, React' });

  const loadJobs = async () => {
    try {
      const endpoint = user?.role === 'ROLE_COMPANY' ? '/company/jobs' : '/jobs';
      const { data } = await api.get(endpoint);
      setJobs(data);
    } catch {
      setJobs([]);
    }
  };

  const loadApplications = async () => {
    if (user?.role !== 'ROLE_STUDENT') {
      setApplications([]);
      return;
    }

    try {
      const { data } = await api.get('/applications/me');
      setApplications(data);
    } catch {
      setApplications([]);
    }
  };

  useEffect(() => {
    loadJobs();
    loadApplications();
  }, []);

  useEffect(() => {
    localStorage.setItem(savedJobsKey, JSON.stringify(savedJobs));
  }, [savedJobs]);

  const createJob = async (event) => {
    event.preventDefault();
    try {
      await api.post('/company/jobs', {
        ...form,
        packageLpa: Number(form.packageLpa),
        minCgpa: form.minCgpa ? Number(form.minCgpa) : null,
        maxBacklogs: form.maxBacklogs ? Number(form.maxBacklogs) : null,
        requiredSkills: form.requiredSkills.split(',').map((item) => item.trim()),
      });
      toast.success('Job posted');
      setForm({ title: '', role: '', packageLpa: '', location: '', applicationDeadline: '', branchCriteria: '', minCgpa: '', maxBacklogs: '', description: '', jobType: 'Full-time', oaLink: '', requiredSkills: 'Java, Spring Boot, React' });
      loadJobs();
    } catch (error) {
      toast.error(error?.response?.data?.message || 'Could not post job');
    }
  };

  const apply = async (id) => {
    try {
      await api.post(`/applications/jobs/${id}`);
      toast.success('Application submitted');
      await loadApplications();
    } catch (error) {
      toast.error(error?.response?.data?.message || 'Apply failed');
    }
  };

  const toggleSavedJob = (job) => {
    setSavedJobs((current) => {
      const exists = current.some((item) => item.id === job.id);
      if (exists) {
        toast.success('Removed from saved jobs');
        return current.filter((item) => item.id !== job.id);
      }

      toast.success('Saved for later');
      return [job, ...current];
    });
  };

  const applicationByJobId = new Map(applications.map((application) => [application.jobId, application]));

  return (
    <div className="space-y-8">
      {user?.role === 'ROLE_COMPANY' && (
        <form onSubmit={createJob} className="glass-panel rounded-[28px] p-6">
          <h3 className="font-display text-2xl font-bold">Post a new job</h3>
          <div className="mt-5 grid gap-4 md:grid-cols-2 xl:grid-cols-3">
            {['title', 'role', 'packageLpa', 'location', 'applicationDeadline', 'branchCriteria', 'minCgpa', 'maxBacklogs', 'oaLink'].map((field) => (
              <input key={field} value={form[field]} onChange={(e) => setForm({ ...form, [field]: e.target.value })} className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder={field} type={field.includes('date') || field === 'applicationDeadline' ? 'date' : field.includes('Cgpa') || field.includes('package') || field.includes('Backlogs') ? 'number' : 'text'} />
            ))}
            <textarea value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} className="min-h-[120px] rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3 md:col-span-2 xl:col-span-3" placeholder="Description" />
            <input value={form.requiredSkills} onChange={(e) => setForm({ ...form, requiredSkills: e.target.value })} className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3 md:col-span-2 xl:col-span-3" placeholder="Required skills, comma separated" />
          </div>
          <button className="mt-5 rounded-2xl bg-sky-500 px-5 py-3 font-semibold text-white">Publish</button>
        </form>
      )}

      <div className="glass-panel rounded-[28px] p-6">
        <div className="flex flex-wrap items-center justify-between gap-3">
          <h3 className="font-display text-2xl font-bold">{user?.role === 'ROLE_COMPANY' ? 'My posted jobs' : 'Available jobs'}</h3>
          {user?.role === 'ROLE_STUDENT' && (
            <div className="rounded-full border border-white/10 bg-white/5 px-4 py-2 text-sm text-slate-300">
              Saved jobs: <span className="font-semibold text-white">{savedJobs.length}</span> · Applications: <span className="font-semibold text-white">{applications.length}</span>
            </div>
          )}
        </div>
        {user?.role === 'ROLE_STUDENT' && applications.length > 0 && (
          <div className="mt-5 rounded-[24px] border border-cyan-400/15 bg-cyan-400/5 p-5">
            <h4 className="font-semibold text-white">Your application tracker</h4>
            <div className="mt-4 grid gap-3 lg:grid-cols-2">
              {applications.slice(0, 4).map((application) => (
                <div key={application.id} className="rounded-2xl border border-white/8 bg-slate-950/50 p-4 text-sm text-slate-300">
                  <div className="flex items-start justify-between gap-3">
                    <div>
                      <div className="font-medium text-white">{application.jobTitle}</div>
                      <div className="text-xs text-slate-400">Applied {new Date(application.appliedAt).toLocaleDateString()}</div>
                    </div>
                    <span className="rounded-full bg-white/10 px-3 py-1 text-xs text-sky-200">{application.status}</span>
                  </div>
                  {application.remarks && <div className="mt-2 text-xs text-slate-400">{application.remarks}</div>}
                </div>
              ))}
            </div>
          </div>
        )}
        <div className="mt-5 grid gap-4 xl:grid-cols-2">
          {jobs.map((job) => (
            <div key={job.id} className="rounded-[24px] border border-white/8 bg-white/5 p-5">
              <div className="flex items-start justify-between gap-4">
                <div>
                  <p className="text-sm text-sky-300">{job.companyName}</p>
                  <h4 className="mt-1 text-lg font-semibold">{job.title}</h4>
                  <p className="mt-2 text-sm text-slate-400">{job.role} · {job.location} · {job.jobType}</p>
                </div>
                <div className="rounded-full bg-sky-500/15 px-3 py-1 text-xs text-sky-200">{job.packageLpa} LPA</div>
              </div>
              <p className="mt-4 text-sm text-slate-300 line-clamp-3">{job.description}</p>
              <div className="mt-4 flex flex-wrap gap-2 text-xs text-slate-300">
                {(job.requiredSkills || []).map((skill) => <span key={skill} className="rounded-full border border-white/10 px-3 py-1">{skill}</span>)}
              </div>
              {user?.role === 'ROLE_STUDENT' && (
                <div className="mt-5 flex flex-wrap gap-3">
                  <button
                    onClick={() => apply(job.id)}
                    disabled={applicationByJobId.has(job.id)}
                    className="rounded-2xl bg-white/10 px-4 py-2 text-sm font-semibold hover:bg-white/15 disabled:cursor-not-allowed disabled:opacity-50"
                  >
                    {applicationByJobId.has(job.id) ? 'Applied' : 'Apply now'}
                  </button>
                  <button
                    onClick={() => toggleSavedJob(job)}
                    className="rounded-2xl border border-white/10 bg-slate-950/40 px-4 py-2 text-sm font-semibold text-slate-200 hover:bg-white/10"
                  >
                    {savedJobs.some((item) => item.id === job.id) ? 'Remove saved' : 'Save for later'}
                  </button>
                  {applicationByJobId.has(job.id) && (
                    <div className="flex items-center rounded-2xl border border-emerald-400/20 bg-emerald-400/10 px-4 py-2 text-sm text-emerald-200">
                      Track: {applicationByJobId.get(job.id).status}
                    </div>
                  )}
                </div>
              )}
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
