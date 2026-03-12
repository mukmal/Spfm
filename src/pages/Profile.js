import React, { useEffect, useState } from "react";
import api from "../api/axios";

import {
  Container,
  Card,
  CardContent,
  TextField,
  Button,
  Typography,
  Avatar,
  Grid,
  Divider
} from "@mui/material";

function Profile() {

  const [profile, setProfile] = useState({
    name: "",
    email: "",
    mobile: ""
  });

  const [password, setPassword] = useState({
    oldPassword: "",
    newPassword: ""
  });

  // fetch profile
  const fetchProfile = async () => {
    try {
      const res = await api.get("/profile");
      setProfile(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    fetchProfile();
  }, []);

  // update profile
  const updateProfile = async () => {
    try {
      await api.put("/profile", profile);
      alert("Profile updated successfully");
    } catch (err) {
      alert("Error updating profile");
    }
  };

  // change password
  const changePassword = async () => {
    try {
      await api.post("/profile/change-password", password);
      alert("Password changed successfully");
    } catch (err) {
      alert("Error changing password");
    }
  };

  return (
    <Container maxWidth="md" style={{ marginTop: "30px" }}>

      <Card elevation={4}>
        <CardContent>

          <Grid container spacing={3} alignItems="center">

            <Grid item xs={12} md={3} style={{ textAlign: "center" }}>
              <Avatar
                sx={{ width: 80, height: 80, margin: "auto" }}
              >
                {profile.name ? profile.name.charAt(0) : "U"}
              </Avatar>
            </Grid>

            <Grid item xs={12} md={9}>
              <Typography variant="h5">
                {profile.name}
              </Typography>
              <Typography color="textSecondary">
                {profile.email}
              </Typography>
            </Grid>

          </Grid>

          <Divider style={{ margin: "20px 0" }} />

          <Typography variant="h6" gutterBottom>
            Profile Information
          </Typography>

          <TextField
            label="Name"
            fullWidth
            margin="normal"
            value={profile.name}
            onChange={(e) =>
              setProfile({ ...profile, name: e.target.value })
            }
          />

          <TextField
            label="Email"
            fullWidth
            margin="normal"
            value={profile.email}
            disabled
          />

          <TextField
            label="Mobile"
            fullWidth
            margin="normal"
            value={profile.mobile}
            onChange={(e) =>
              setProfile({ ...profile, mobile: e.target.value })
            }
          />

          <Button
            variant="contained"
            color="primary"
            style={{ marginTop: "10px" }}
            onClick={updateProfile}
          >
            Update Profile
          </Button>

          <Divider style={{ margin: "30px 0" }} />

          <Typography variant="h6" gutterBottom>
            Change Password
          </Typography>

          <TextField
            label="Old Password"
            type="password"
            fullWidth
            margin="normal"
            onChange={(e) =>
              setPassword({ ...password, oldPassword: e.target.value })
            }
          />

          <TextField
            label="New Password"
            type="password"
            fullWidth
            margin="normal"
            onChange={(e) =>
              setPassword({ ...password, newPassword: e.target.value })
            }
          />

          <Button
            variant="contained"
            color="error"
            style={{ marginTop: "10px" }}
            onClick={changePassword}
          >
            Change Password
          </Button>

        </CardContent>
      </Card>

    </Container>
  );
}

export default Profile;