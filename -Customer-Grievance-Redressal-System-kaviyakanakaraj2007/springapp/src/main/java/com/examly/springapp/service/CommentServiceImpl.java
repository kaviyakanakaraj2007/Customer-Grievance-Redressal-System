package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.GrievanceRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private GrievanceRepository grievanceRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public Comment addComment(Comment comment) {
        // Ensure grievance and user exist before saving comment
        if (comment.getGrievance() != null && comment.getGrievance().getGrievanceId() != null) {
            Grievance grievance = grievanceRepository.findById(comment.getGrievance().getGrievanceId()).orElse(null);
            comment.setGrievance(grievance);
        }
        
        if (comment.getUser() != null && comment.getUser().getUserId() != null) {
            User user = userRepository.findById(comment.getUser().getUserId()).orElse(null);
            comment.setUser(user);
        }
        
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @Override
    public Comment getCommentById(int id) {
        return commentRepository.findById(id).orElse(null);
    }

    @Override
    public Comment updateComment(int id, Comment comment) {
        Comment existing = commentRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setContent(comment.getContent());
            existing.setIsInternal(comment.getIsInternal());
            return commentRepository.save(existing);
        }
        return null;
    }
}