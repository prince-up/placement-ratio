import React, { useState } from 'react';
import api from '../services/api';
import toast from 'react-hot-toast';

export default function ResumeAnalyzerPage() {
  const [file, setFile] = useState(null);
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  const analyze = async (event) => {
    event.preventDefault();
    if (!file) return toast.error('Choose a resume file first');
    setLoading(true);
    const formData = new FormData();
    formData.append('file', file);
    try {
      const { data } = await api.post('/resume/analyze', formData, { headers: { 'Content-Type': 'multipart/form-data' } });
      setResult(data);
      toast.success('Resume analyzed');
    } catch (error) {
      toast.error(error?.response?.data?.message || 'Analysis failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="grid gap-6 xl:grid-cols-[0.9fr_1.1fr]">
      <form onSubmit={analyze} className="glass-panel rounded-[28px] p-6">
        <h3 className="font-display text-2xl font-bold">AI Resume Analyzer</h3>
        <p className="mt-2 text-sm text-slate-400">Upload a PDF, DOC, or DOCX resume to get a score, missing skills, and improvement suggestions.</p>
        <label className="mt-6 flex min-h-48 cursor-pointer items-center justify-center rounded-[24px] border border-dashed border-white/15 bg-white/5 px-4 py-8 text-center text-slate-300">
          <input type="file" className="hidden" accept=".pdf,.doc,.docx" onChange={(e) => setFile(e.target.files?.[0] || null)} />
          <span>{file ? file.name : 'Drop resume here or click to upload'}</span>
        </label>
        <button disabled={loading} className="mt-5 rounded-2xl bg-sky-500 px-5 py-3 font-semibold text-white disabled:opacity-60">{loading ? 'Analyzing...' : 'Analyze resume'}</button>
      </form>
      <div className="glass-panel rounded-[28px] p-6">
        <h3 className="font-display text-2xl font-bold">Analysis result</h3>
        {result ? (
          <div className="mt-5 space-y-4">
            <div className="grid gap-4 md:grid-cols-3">
              <div className="rounded-3xl border border-white/8 bg-white/5 p-5"><div className="text-sm text-slate-400">ATS score</div><div className="mt-2 text-3xl font-bold">{result.atsScore}%</div></div>
              <div className="rounded-3xl border border-white/8 bg-white/5 p-5"><div className="text-sm text-slate-400">Job match</div><div className="mt-2 text-3xl font-bold">{result.jobMatchPercentage}%</div></div>
              <div className="rounded-3xl border border-white/8 bg-white/5 p-5"><div className="text-sm text-slate-400">Skills found</div><div className="mt-2 text-3xl font-bold">{result.extractedSkills.length}</div></div>
            </div>
            <div className="rounded-3xl border border-white/8 bg-white/5 p-5">
              <div className="text-sm text-slate-400">Missing skills</div>
              <div className="mt-2 flex flex-wrap gap-2">{result.missingSkills.map((skill) => <span key={skill} className="rounded-full bg-slate-900 px-3 py-1 text-sm text-slate-200">{skill}</span>)}</div>
            </div>
            <div className="rounded-3xl border border-white/8 bg-white/5 p-5">
              <div className="text-sm text-slate-400">Suggestions</div>
              <ul className="mt-2 space-y-2 text-sm text-slate-200">{result.suggestions.map((item) => <li key={item}>• {item}</li>)}</ul>
            </div>
          </div>
        ) : <div className="mt-5 rounded-3xl border border-white/8 bg-white/5 p-5 text-slate-400">Upload a resume to see the AI score and placement recommendations.</div>}
      </div>
    </div>
  );
}
