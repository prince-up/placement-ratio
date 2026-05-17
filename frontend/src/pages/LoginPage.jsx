import React, { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { motion } from 'framer-motion';
import { BadgeCheck, ArrowRight } from 'lucide-react';
import { useAuth } from '../context/AuthContext';
import toast from 'react-hot-toast';

export default function LoginPage() {
  const [form, setForm] = useState({ email: '', password: '' });
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  useEffect(() => {
    localStorage.removeItem('spms_token');
    localStorage.removeItem('spms_user');
  }, []);

  const submit = async (event) => {
    event.preventDefault();
    setLoading(true);
    try {
      const data = await login(form);
      toast.success('Welcome back');
      navigate(data.role === 'ROLE_ADMIN' ? '/admin' : data.role === 'ROLE_COMPANY' ? '/company' : '/student');
    } catch (error) {
      toast.error(error?.response?.data?.message || 'Login failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-grid-fade px-4 py-10 text-white md:px-6 lg:px-8">
      <div className="mx-auto grid min-h-[calc(100vh-5rem)] max-w-6xl overflow-hidden rounded-[32px] border border-white/10 bg-slate-950/70 shadow-glow backdrop-blur-xl lg:grid-cols-[1.1fr_0.9fr]">
        <motion.div initial={{ opacity: 0, x: -30 }} animate={{ opacity: 1, x: 0 }} className="relative flex flex-col justify-between overflow-hidden border-b border-white/10 p-8 lg:border-b-0 lg:border-r">
          <div className="absolute inset-0 bg-[radial-gradient(circle_at_top_right,rgba(56,189,248,0.22),transparent_30%),radial-gradient(circle_at_bottom_left,rgba(59,130,246,0.18),transparent_35%)]" />
          <div className="relative">
            <div className="mb-6 inline-flex items-center gap-2 rounded-full border border-sky-400/30 bg-sky-500/10 px-4 py-2 text-sm text-sky-200">
              <BadgeCheck className="h-4 w-4" />
              Placement portal
            </div>
            <h1 className="font-display text-5xl font-bold leading-tight md:text-6xl">Smart Placement Management System</h1>
            <p className="mt-5 max-w-xl text-lg leading-8 text-slate-300">
              Manage students, companies, assessments, interviews, analytics, and recruiter workflows from one premium portal.
            </p>
          </div>
          <div className="relative grid gap-4 md:grid-cols-3">
            {['JWT security', 'AI resume analyzer', 'Real-time notifications'].map((item) => (
              <div key={item} className="rounded-3xl border border-white/10 bg-white/5 p-4 text-sm text-slate-200">
                {item}
              </div>
            ))}
          </div>
        </motion.div>

        <div className="flex items-center justify-center p-8">
          <motion.form initial={{ opacity: 0, y: 24 }} animate={{ opacity: 1, y: 0 }} onSubmit={submit} className="w-full max-w-md rounded-[28px] border border-white/10 bg-white/5 p-8">
            <h2 className="font-display text-3xl font-bold">Sign in</h2>
            <p className="mt-2 text-sm text-slate-300">Access student, company, or admin dashboards.</p>
            <div className="mt-8 space-y-4">
              <input className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3 outline-none ring-0 placeholder:text-slate-500" placeholder="Email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
              <input type="password" className="w-full rounded-2xl border border-white/10 bg-slate-950/70 px-4 py-3 outline-none ring-0 placeholder:text-slate-500" placeholder="Password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} />
            </div>
            <button disabled={loading} className="mt-6 inline-flex w-full items-center justify-center gap-2 rounded-2xl bg-sky-500 px-4 py-3 font-semibold text-white transition hover:bg-sky-400 disabled:cursor-not-allowed disabled:opacity-60" type="submit">
              {loading ? 'Signing in...' : 'Continue'}
              <ArrowRight className="h-4 w-4" />
            </button>
            <p className="mt-4 text-center text-sm text-slate-400">
              New here? <Link className="text-sky-300 hover:text-sky-200" to="/register">Create an account</Link>
            </p>
          </motion.form>
        </div>
      </div>
    </div>
  );
}
