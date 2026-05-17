/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{js,jsx}'],
  darkMode: 'class',
  theme: {
    extend: {
      colors: {
        bg: '#050816',
        panel: '#0B1120',
        panel2: '#111827',
        accent: {
          50: '#eff6ff',
          100: '#dbeafe',
          200: '#bfdbfe',
          300: '#93c5fd',
          400: '#60a5fa',
          500: '#3b82f6',
          600: '#2563eb',
          700: '#1d4ed8',
        },
      },
      boxShadow: {
        glow: '0 0 0 1px rgba(59,130,246,.25), 0 20px 60px rgba(15,23,42,.45)',
      },
      backgroundImage: {
        'grid-fade': 'radial-gradient(circle at top, rgba(59,130,246,.18), transparent 30%), linear-gradient(180deg, rgba(2,6,23,.92), rgba(15,23,42,.98))',
      },
      keyframes: {
        floatSlow: {
          '0%, 100%': { transform: 'translateY(0px)' },
          '50%': { transform: 'translateY(-10px)' },
        },
      },
      animation: {
        floatSlow: 'floatSlow 8s ease-in-out infinite',
      },
    },
  },
  plugins: [],
};
