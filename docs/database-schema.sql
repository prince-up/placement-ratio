-- Smart Placement Management System schema (PostgreSQL)

create table users (
  id bigserial primary key,
  full_name varchar(120) not null,
  email varchar(120) not null unique,
  password varchar(255) not null,
  role varchar(30) not null,
  enabled boolean not null default true,
  created_at timestamp,
  updated_at timestamp
);

create table students (
  user_id bigint primary key references users(id) on delete cascade,
  enrollment_no varchar(20) not null unique,
  branch varchar(10) not null,
  cgpa numeric(3,2) not null,
  backlogs int not null default 0,
  phone varchar(60),
  address varchar(250),
  college_name varchar(150),
  graduation_year varchar(50),
  profile_image_url varchar(255)
);

create table admins (
  user_id bigint primary key references users(id) on delete cascade,
  employee_code varchar(80),
  department varchar(120)
);

create table companies (
  user_id bigint primary key references users(id) on delete cascade,
  company_name varchar(120) not null,
  website varchar(120),
  industry varchar(80),
  contact_person varchar(120),
  contact_number varchar(80),
  description varchar(255)
);

create table skills (
  id bigserial primary key,
  name varchar(100) not null unique,
  category varchar(255)
);

create table student_skills (
  student_id bigint references students(user_id) on delete cascade,
  skill_id bigint references skills(id) on delete cascade,
  primary key (student_id, skill_id)
);

create table student_achievements (
  student_id bigint references students(user_id) on delete cascade,
  achievement varchar(255)
);

create table jobs (
  id bigserial primary key,
  company_id bigint not null references companies(user_id) on delete cascade,
  title varchar(140) not null,
  role varchar(100) not null,
  description varchar(500),
  package_lpa numeric(12,2) not null,
  location varchar(100),
  job_type varchar(100),
  branch_criteria varchar(80),
  min_cgpa double precision,
  max_backlogs int,
  application_deadline date not null,
  oa_link varchar(255),
  active boolean not null default true
);

create table job_required_skills (
  job_id bigint references jobs(id) on delete cascade,
  skill_id bigint references skills(id) on delete cascade,
  primary key (job_id, skill_id)
);

create table applications (
  id bigserial primary key,
  student_id bigint not null references students(user_id) on delete cascade,
  job_id bigint not null references jobs(id) on delete cascade,
  status varchar(40) not null,
  remarks varchar(255),
  applied_at timestamp,
  updated_at timestamp,
  unique(student_id, job_id)
);

create table resumes (
  id bigserial primary key,
  student_id bigint not null references students(user_id) on delete cascade,
  file_name varchar(180) not null,
  file_url varchar(500) not null,
  file_type varchar(20),
  file_size bigint,
  ats_score varchar(50),
  extracted_skills varchar(500),
  missing_skills varchar(500),
  suggestions varchar(500),
  uploaded_at timestamp
);

create table oa_results (
  id bigserial primary key,
  application_id bigint not null unique references applications(id) on delete cascade,
  score double precision not null,
  status varchar(120),
  feedback varchar(500),
  attempted_at timestamp
);

create table interviews (
  id bigserial primary key,
  application_id bigint not null unique references applications(id) on delete cascade,
  scheduled_at timestamp not null,
  meeting_link varchar(255),
  interviewer_name varchar(120),
  round_name varchar(100),
  status varchar(30) not null,
  feedback varchar(500)
);

create table notifications (
  id bigserial primary key,
  user_id bigint not null references users(id) on delete cascade,
  title varchar(160) not null,
  message varchar(500) not null,
  category varchar(60),
  read_status boolean not null default false,
  created_at timestamp
);

create table analytics (
  id bigserial primary key,
  snapshot_date date not null unique,
  total_students int not null,
  placed_students int not null,
  active_companies int not null,
  placement_percentage double precision not null,
  highest_package double precision not null,
  average_package double precision not null,
  department_wise_summary varchar(500)
);

create table leaderboard (
  id bigserial primary key,
  student_id bigint not null references students(user_id) on delete cascade,
  rank_position int not null,
  placement_score double precision not null,
  interviews_cleared int not null,
  highest_oa_score double precision not null
);

create table eligibility_rules (
  id bigserial primary key,
  job_id bigint references jobs(id) on delete cascade,
  min_cgpa double precision not null,
  max_backlogs int not null,
  branch varchar(80),
  required_skills varchar(500),
  notes varchar(500)
);

create table placement_drives (
  id bigserial primary key,
  title varchar(160) not null,
  description varchar(500),
  created_by_admin_id bigint references admins(user_id) on delete set null,
  start_date date not null,
  end_date date not null,
  status varchar(80)
);

create table activity_logs (
  id bigserial primary key,
  actor_email varchar(120) not null,
  action_type varchar(120) not null,
  description varchar(500) not null,
  created_at timestamp
);

create index idx_jobs_company on jobs(company_id);
create index idx_jobs_deadline on jobs(application_deadline);
create index idx_applications_student on applications(student_id);
create index idx_applications_job on applications(job_id);
create index idx_notifications_user on notifications(user_id);
create index idx_resume_student on resumes(student_id);
create index idx_leaderboard_rank on leaderboard(rank_position);
