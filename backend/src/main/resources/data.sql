insert into skills (id, name, category) values
  (1, 'Java', 'Backend'),
  (2, 'Spring Boot', 'Backend'),
  (3, 'React', 'Frontend'),
  (4, 'SQL', 'Database'),
  (5, 'DSA', 'Core'),
  (6, 'Communication', 'Soft Skill')
on conflict (id) do nothing;
