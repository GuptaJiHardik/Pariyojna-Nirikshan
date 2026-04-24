
INSERT INTO roles (name) VALUES ('ROLE_ADMIN'),('ROLE_MINISTRY_OFFICER'),('ROLE_REVIEWER'),('ROLE_DECISION_MAKER') ON CONFLICT DO NOTHING;
INSERT INTO ministries (code,name,description) VALUES
('MOT','Ministry of Tourism','Primary ministry for tourism development in India'),
('MORD','Ministry of Rural Development','Rural development and Panchayati Raj initiatives'),
('MOC','Ministry of Culture','Cultural heritage preservation and promotion'),
('MOEF','Ministry of Environment','Environment, Forest and Climate Change'),
('MSME','Ministry of MSME','Micro, Small and Medium Enterprises') ON CONFLICT DO NOTHING;
INSERT INTO schemes (code,name,description,ministry_id) VALUES
('SWADESH-DARSHAN','Swadesh Darshan Scheme','Integrated development of theme-based tourist circuits',(SELECT id FROM ministries WHERE code='MOT')),
('PRASHAD','PRASHAD Scheme','Pilgrimage Rejuvenation and Spiritual Heritage Augmentation Drive',(SELECT id FROM ministries WHERE code='MOT')),
('HUNAR-SE-ROZGAR','Hunar Se Rozgar Tak','Skill development for youth in hospitality sector',(SELECT id FROM ministries WHERE code='MOT')),
('ADOPT-A-HERITAGE','Adopt A Heritage Scheme','Private sector participation in heritage maintenance',(SELECT id FROM ministries WHERE code='MOT')),
('REGIONAL-CONNECT','Regional Connectivity Scheme','Improve connectivity to tourist destinations',(SELECT id FROM ministries WHERE code='MOT')) ON CONFLICT DO NOTHING;
-- Admin user password: Admin@123 (bcrypt strength 12)
INSERT INTO users (username,email,password_hash,first_name,last_name,is_active,is_email_verified,designation)
VALUES ('admin','admin@pariyojna.gov.in','$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/Lewc3hAQdRCN1JA.K','System','Administrator',true,true,'System Administrator') ON CONFLICT DO NOTHING;
INSERT INTO user_roles (user_id,role_id) SELECT u.id,r.id FROM users u,roles r WHERE u.username='admin' AND r.name='ROLE_ADMIN' ON CONFLICT DO NOTHING;
-- Reviewer user password: Reviewer@123
INSERT INTO users (username,email,password_hash,first_name,last_name,is_active,is_email_verified,designation,ministry_id)
VALUES ('reviewer1','reviewer@pariyojna.gov.in','$2a$12$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lDsi','Raj','Kumar',true,true,'Senior Reviewer',(SELECT id FROM ministries WHERE code='MOT')) ON CONFLICT DO NOTHING;
INSERT INTO user_roles (user_id,role_id) SELECT u.id,r.id FROM users u,roles r WHERE u.username='reviewer1' AND r.name='ROLE_REVIEWER' ON CONFLICT DO NOTHING;
