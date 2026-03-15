package com.csg.api.service;

import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import org.springframework.stereotype.Service;

import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TreeService {

    public List<TreeNode> buildTree(List<INode> nodes) {
        return buildTree(nodes, 0);
    }




    public List<TreeNode> buildTree(List<INode> nodes, int id) {
        return buildTree(null, id, nodes);
    }

    public List<TreeNode> buildTreeByCode(List<INode> nodes,String pCode) {
        return buildTreeByCode(null, pCode, nodes);
    }

    public List<TreeNode> buildTree(String key, Integer id, @NotNull List<INode> nodes) {
        List<INode> list = nodes.stream().filter(iNode -> iNode.getParentId().equals(id)).collect(Collectors.toList());
        if (list.isEmpty()) {
            return null;
        }
        List<TreeNode> treeNodes = new ArrayList<>();
        for (INode iNode : list) {
            TreeNode node = TreeNode.build(iNode);
            node.setKey(key == null ? iNode.getKey() + "" : key + "-" + iNode.getKey());
            List<TreeNode> children = buildTree(node.getKey(), iNode.getId(), nodes);
            node.setChildren(children);
            node.setLeaf(iNode.IsLeaf() == null ? children == null : node.isLeaf());
            treeNodes.add(node);
        }
        return treeNodes;
    }

    public List<TreeNode> buildTreeByCode(String key, String pCode, @NotNull List<INode> nodes) {
        List<INode> list = nodes.stream().filter(iNode -> {
            if(pCode == null){
                return iNode.getParentCode() == null;
            }else{
                if(iNode.getParentCode() != null){
                    return iNode.getParentCode().equals(pCode);
                }
            }
            return false;
        }  ).collect(Collectors.toList());
        if (list.isEmpty()) {
            return null;
        }
        list.sort(Comparator.comparing(INode::getSort));
        List<TreeNode> treeNodes = new ArrayList<>();
        for (INode iNode : list) {
            TreeNode node = TreeNode.build(iNode);
            node.setKey(iNode.getKey());
            List<TreeNode> children = buildTreeByCode(node.getKey(), iNode.getCode(), nodes);
            node.setChildren(children);
            node.setLeaf(iNode.IsLeaf() == null ? children == null : node.isLeaf());
            treeNodes.add(node);
        }
        return treeNodes;
    }

}
