import React, { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import toast from 'react-hot-toast';

const base = { fullName: '', email: '', password: '', role: 'ROLE_STUDENT', enrollmentNo: '', branch: '', cgpa: '', backlogs: '', companyName: '', website: '' };

export default function RegisterPage() {
  const [form, setForm] = useState(base);
  const [loading, setLoading] = useState(false);
  const { register } = useAuth();
  const navigate = useNavigate();

  useEffect(() => {
    localStorage.removeItem('spms_token');
    localStorage.removeItem('spms_user');
  }, []);

  const submit = async (event) => {
    event.preventDefault();
    setLoading(true);
    try {
      const payload = { ...form, cgpa: form.cgpa ? Number(form.cgpa) : null, backlogs: form.backlogs ? Number(form.backlogs) : null };
      const data = await register(payload);
      toast.success('Account created');
      navigate(data.role === 'ROLE_ADMIN' ? '/admin' : data.role === 'ROLE_COMPANY' ? '/company' : '/student');
    } catch (error) {
      toast.error(error?.response?.data?.message || 'Registration failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="flex min-h-screen items-center justify-center px-4 py-10">
      <form onSubmit={submit} className="glass-panel w-full max-w-3xl rounded-[28px] p-8">
        <h1 className="font-display text-3xl font-bold">Create account</h1>
        <p className="mt-2 text-slate-300">Register as a student, company recruiter, or admin.</p>
        <div className="mt-8 grid gap-4 md:grid-cols-2">
          <input className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Full name" value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} />
          <input className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
          <input type="password" className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} />
          <select className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" value={form.role} onChange={(e) => setForm({ ...form, role: e.target.value })}>
            <option value="ROLE_STUDENT">Student</option>
            <option value="ROLE_COMPANY">Company Recruiter</option>
            <option value="ROLE_ADMIN">Admin</option>
          </select>
          {form.role === 'ROLE_STUDENT' && <input className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Enrollment no." value={form.enrollmentNo} onChange={(e) => setForm({ ...form, enrollmentNo: e.target.value })} />}
          {form.role === 'ROLE_STUDENT' && <input className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Branch" value={form.branch} onChange={(e) => setForm({ ...form, branch: e.target.value })} />}
          {form.role === 'ROLE_STUDENT' && <input type="number" step="0.01" className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="CGPA" value={form.cgpa} onChange={(e) => setForm({ ...form, cgpa: e.target.value })} />}
          {form.role === 'ROLE_STUDENT' && <input type="number" className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Backlogs" value={form.backlogs} onChange={(e) => setForm({ ...form, backlogs: e.target.value })} />}
          {form.role === 'ROLE_COMPANY' && <input className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Company name" value={form.companyName} onChange={(e) => setForm({ ...form, companyName: e.target.value })} />}
          {form.role === 'ROLE_COMPANY' && <input className="rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3" placeholder="Website" value={form.website} onChange={(e) => setForm({ ...form, website: e.target.value })} />}
        </div>
        <button disabled={loading} className="mt-6 rounded-2xl bg-sky-500 px-5 py-3 font-semibold text-white disabled:opacity-60" type="submit">{loading ? 'Creating...' : 'Create account'}</button>
        <p className="mt-4 text-sm text-slate-400">Already have an account? <Link className="text-sky-300" to="/login">Sign in</Link></p>
      </form>
    </div>
  );
}
